package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class i3f {
    public static uq9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = g2f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(g2f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        bd1 bd1Var = new bd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, g2f.a(jSONObject2.optString("name")), g2f.a(jSONObject2.optString("address_line1")), g2f.a(jSONObject2.optString("address_line2")), g2f.a(jSONObject2.optString("address_city")), g2f.a(jSONObject2.optString("address_state")), g2f.a(jSONObject2.optString("address_zip")), g2f.a(jSONObject2.optString("address_country")), j2f.a(g2f.a(jSONObject2.optString("brand"))), g2f.a(jSONObject2.optString("last4")), g2f.a(jSONObject2.optString("fingerprint")), j2f.b(g2f.a(jSONObject2.optString("funding"))), g2f.a(jSONObject2.optString("country")), g2f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new uq9(a, valueOf, bd1Var, str2);
    }
}
