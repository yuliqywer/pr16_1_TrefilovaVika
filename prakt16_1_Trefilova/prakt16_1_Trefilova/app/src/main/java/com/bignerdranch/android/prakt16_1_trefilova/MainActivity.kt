package com.bignerdranch.android.prakt16_1_trefilova

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    lateinit var login: EditText
    lateinit var password: EditText
    lateinit var pref: SharedPreferences
    lateinit var ter: SharedPreferences.Editor
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        login = findViewById(R.id.login)
        password = findViewById(R.id.pass)
    }
    fun handler(v: View) {
        when (v.id) {
            R.id.save -> {
                pref = getPreferences(MODE_PRIVATE)
                ter = pref.edit()
                ter.putString("login", login.text.toString())
                ter.putString("password", password.text.toString())
                ter.apply()
                Toast.makeText(this, "Данные сохранены", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("USER_LOGIN", login.text.toString())
                startActivity(intent)
            }

            R.id.load -> {
                pref = getPreferences(MODE_PRIVATE)
                login.setText(pref.getString("login", ""))
                password.setText(pref.getString("password", ""))
                Toast.makeText(this, "Данные загружены", Toast.LENGTH_SHORT).show()
            }
        }
    }
}