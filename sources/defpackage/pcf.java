package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class pcf {
    public static en9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = vaf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(vaf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, vaf.a(jSONObject2.optString("name")), vaf.a(jSONObject2.optString("address_line1")), vaf.a(jSONObject2.optString("address_line2")), vaf.a(jSONObject2.optString("address_city")), vaf.a(jSONObject2.optString("address_state")), vaf.a(jSONObject2.optString("address_zip")), vaf.a(jSONObject2.optString("address_country")), yaf.a(vaf.a(jSONObject2.optString("brand"))), vaf.a(jSONObject2.optString("last4")), vaf.a(jSONObject2.optString("fingerprint")), yaf.b(vaf.a(jSONObject2.optString("funding"))), vaf.a(jSONObject2.optString("country")), vaf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new en9(a, valueOf, ne1Var, str2);
    }
}
