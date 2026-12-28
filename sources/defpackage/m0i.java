package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class m0i {
    public static wa7 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = byh.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(byh.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        pe1 pe1Var = new pe1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, byh.a(jSONObject2.optString("name")), byh.a(jSONObject2.optString("address_line1")), byh.a(jSONObject2.optString("address_line2")), byh.a(jSONObject2.optString("address_city")), byh.a(jSONObject2.optString("address_state")), byh.a(jSONObject2.optString("address_zip")), byh.a(jSONObject2.optString("address_country")), xyh.a(byh.a(jSONObject2.optString("brand"))), byh.a(jSONObject2.optString("last4")), byh.a(jSONObject2.optString("fingerprint")), xyh.b(byh.a(jSONObject2.optString("funding"))), byh.a(jSONObject2.optString("country")), byh.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new wa7(a, valueOf, pe1Var, str2);
    }
}
