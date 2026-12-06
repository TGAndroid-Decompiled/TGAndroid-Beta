package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class c9f {
    public static ou9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = b8f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(b8f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        fe1 fe1Var = new fe1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, b8f.a(jSONObject2.optString("name")), b8f.a(jSONObject2.optString("address_line1")), b8f.a(jSONObject2.optString("address_line2")), b8f.a(jSONObject2.optString("address_city")), b8f.a(jSONObject2.optString("address_state")), b8f.a(jSONObject2.optString("address_zip")), b8f.a(jSONObject2.optString("address_country")), d8f.a(b8f.a(jSONObject2.optString("brand"))), b8f.a(jSONObject2.optString("last4")), b8f.a(jSONObject2.optString("fingerprint")), d8f.b(b8f.a(jSONObject2.optString("funding"))), b8f.a(jSONObject2.optString("country")), b8f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ou9(a, valueOf, fe1Var, str2);
    }
}
