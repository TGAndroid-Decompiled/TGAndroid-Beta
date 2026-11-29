package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class u3f {
    public static gq9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = s2f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(s2f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ae1 ae1Var = new ae1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, s2f.a(jSONObject2.optString("name")), s2f.a(jSONObject2.optString("address_line1")), s2f.a(jSONObject2.optString("address_line2")), s2f.a(jSONObject2.optString("address_city")), s2f.a(jSONObject2.optString("address_state")), s2f.a(jSONObject2.optString("address_zip")), s2f.a(jSONObject2.optString("address_country")), v2f.a(s2f.a(jSONObject2.optString("brand"))), s2f.a(jSONObject2.optString("last4")), s2f.a(jSONObject2.optString("fingerprint")), v2f.b(s2f.a(jSONObject2.optString("funding"))), s2f.a(jSONObject2.optString("country")), s2f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new gq9(a, valueOf, ae1Var, str2);
    }
}
