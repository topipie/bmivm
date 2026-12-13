
package com.example.bmivm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Double
        get() {
            return (heightInput.toDoubleOrNull() ?: 0.0) / 100
        }

    private val weight: Double
        get() {
            return weightInput.toDoubleOrNull() ?: 0.0
        }

    val bmi: Double
        get() {
            return if (height > 0 && weight > 0) {
                weight / (height * height)
            } else {
                0.0
            }
        }
}
