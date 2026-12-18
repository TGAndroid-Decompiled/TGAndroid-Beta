package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class nnf {
    public static e29 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = llf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(llf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ef1 ef1Var = new ef1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, llf.a(jSONObject2.optString("name")), llf.a(jSONObject2.optString("address_line1")), llf.a(jSONObject2.optString("address_line2")), llf.a(jSONObject2.optString("address_city")), llf.a(jSONObject2.optString("address_state")), llf.a(jSONObject2.optString("address_zip")), llf.a(jSONObject2.optString("address_country")), nlf.a(llf.a(jSONObject2.optString("brand"))), llf.a(jSONObject2.optString("last4")), llf.a(jSONObject2.optString("fingerprint")), nlf.b(llf.a(jSONObject2.optString("funding"))), llf.a(jSONObject2.optString("country")), llf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new e29(a, valueOf, ef1Var, str2);
    }
}
