package com.example.Controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Model.Customer;

@RestController // @controller + @ResponseBody and all the Handler methods
@RequestMapping("/message") // Global Path
public class MessageRenderController {

	private static final Logger logger = LogManager.getLogger(MessageRenderController.class);

	@GetMapping("/generate")
	public ResponseEntity<Customer> register() {
		Customer cust= new Customer(22, "Sai", 32.2);
		
		HttpStatus status= HttpStatus.OK;

		return new ResponseEntity<Customer>(cust, status);
		}

}
