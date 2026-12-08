package coreservlets.client;

import com.google.gwt.user.client.ui.*;

public class CityOracle extends MultiWordSuggestOracle {
  // City names from
  // http://www.usatoday.com/weather/resources/climate/wusaclim.htm
  private static final String CITY_STRING =
    "Aberdeen,Abilene,Adak,Akron,Alamogordo,Alamosa,Albany,Albuquerque,Alexandria,Allentown," +
    "Bakersfield,Baltimore,Banner Elk,Barbers Point,Bar Harbor,Barre,Barrow,Baton Rouge";
  private static final String[] CITY_ARRAY = CITY_STRING.split(",");
  
  public CityOracle() {
    for(String cityName: CITY_ARRAY) {
      add(cityName);
    }
  }
}
