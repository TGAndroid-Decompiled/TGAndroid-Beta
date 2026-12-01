package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class b6f {
    public static ds9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = a5f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(a5f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        nd1 nd1Var = new nd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, a5f.a(jSONObject2.optString("name")), a5f.a(jSONObject2.optString("address_line1")), a5f.a(jSONObject2.optString("address_line2")), a5f.a(jSONObject2.optString("address_city")), a5f.a(jSONObject2.optString("address_state")), a5f.a(jSONObject2.optString("address_zip")), a5f.a(jSONObject2.optString("address_country")), e5f.a(a5f.a(jSONObject2.optString("brand"))), a5f.a(jSONObject2.optString("last4")), a5f.a(jSONObject2.optString("fingerprint")), e5f.b(a5f.a(jSONObject2.optString("funding"))), a5f.a(jSONObject2.optString("country")), a5f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ds9(a, valueOf, nd1Var, str2);
    }
}
