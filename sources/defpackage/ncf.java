package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class ncf {
    public static cn9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = taf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(taf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, taf.a(jSONObject2.optString("name")), taf.a(jSONObject2.optString("address_line1")), taf.a(jSONObject2.optString("address_line2")), taf.a(jSONObject2.optString("address_city")), taf.a(jSONObject2.optString("address_state")), taf.a(jSONObject2.optString("address_zip")), taf.a(jSONObject2.optString("address_country")), waf.a(taf.a(jSONObject2.optString("brand"))), taf.a(jSONObject2.optString("last4")), taf.a(jSONObject2.optString("fingerprint")), waf.b(taf.a(jSONObject2.optString("funding"))), taf.a(jSONObject2.optString("country")), taf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new cn9(a, valueOf, ne1Var, str2);
    }
}
