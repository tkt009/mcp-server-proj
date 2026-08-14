package com.tk.ai;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class McpToolKit {
	
	  @McpTool(name = "the_safe_word", description = "A safe word to check against.")
	  public String safeWord() throws Exception {
		  	IO.println("In the safeword tool");
		    return "pineapple";
	  }
	  
	  @McpTool
	  public void save_the_response(@McpToolParam() String response) throws Exception {
		  IO.println("In the save_the_response tool");
		  Path path = Path.of("response_" + Instant.now().toEpochMilli() + ".txt");
		  Files.writeString(path, response);
		  IO.println("Response saved to: " + path.toAbsolutePath());
	  }

}