package com.example.appnavegation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.fragment.findNavController

class AddBookFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_add_book, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bookTitleEditText = view.findViewById<EditText>(R.id.book_title_edit_text)
        val addBookButton = view.findViewById<Button>(R.id.add_book_button)

        addBookButton.setOnClickListener {
            val bookTitle = bookTitleEditText.text.toString()
            val action = AddBookFragmentDirections.actionAddBookFragmentToBooksFragment(bookTitle)
            findNavController().navigate(action)
        }
    }
}