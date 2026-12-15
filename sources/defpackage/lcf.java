package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class lcf {
    public static bn9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = raf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(raf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, raf.a(jSONObject2.optString("name")), raf.a(jSONObject2.optString("address_line1")), raf.a(jSONObject2.optString("address_line2")), raf.a(jSONObject2.optString("address_city")), raf.a(jSONObject2.optString("address_state")), raf.a(jSONObject2.optString("address_zip")), raf.a(jSONObject2.optString("address_country")), uaf.a(raf.a(jSONObject2.optString("brand"))), raf.a(jSONObject2.optString("last4")), raf.a(jSONObject2.optString("fingerprint")), uaf.b(raf.a(jSONObject2.optString("funding"))), raf.a(jSONObject2.optString("country")), raf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new bn9(a, valueOf, ne1Var, str2);
    }
}
