package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class o9h {
    public static sh8 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = k7h.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(k7h.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        yf1 yf1Var = new yf1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, k7h.a(jSONObject2.optString("name")), k7h.a(jSONObject2.optString("address_line1")), k7h.a(jSONObject2.optString("address_line2")), k7h.a(jSONObject2.optString("address_city")), k7h.a(jSONObject2.optString("address_state")), k7h.a(jSONObject2.optString("address_zip")), k7h.a(jSONObject2.optString("address_country")), o7h.a(k7h.a(jSONObject2.optString("brand"))), k7h.a(jSONObject2.optString("last4")), k7h.a(jSONObject2.optString("fingerprint")), o7h.b(k7h.a(jSONObject2.optString("funding"))), k7h.a(jSONObject2.optString("country")), k7h.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new sh8(a, valueOf, yf1Var, str2);
    }
}
