package Utils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entity.Candidate;

public class ConvertResultSetToList {
	public static List<Candidate> convertToList(ResultSet rs) throws SQLException {
	    List<Candidate> list = new ArrayList<>();

	    while (rs.next()) {
	        Candidate c = new Candidate(
	            rs.getInt("cId"),        
	            rs.getString("cName"),   
	            rs.getString("cParty"),  
	            rs.getInt("voteCount"),  
	            rs.getInt("voterId")     
	        );
	        list.add(c);
	    }

	    return list;
	}
}
