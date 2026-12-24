package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class cff {
    public static on9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = bef.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(bef.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        je1 je1Var = new je1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, bef.a(jSONObject2.optString("name")), bef.a(jSONObject2.optString("address_line1")), bef.a(jSONObject2.optString("address_line2")), bef.a(jSONObject2.optString("address_city")), bef.a(jSONObject2.optString("address_state")), bef.a(jSONObject2.optString("address_zip")), bef.a(jSONObject2.optString("address_country")), def.a(bef.a(jSONObject2.optString("brand"))), bef.a(jSONObject2.optString("last4")), bef.a(jSONObject2.optString("fingerprint")), def.b(bef.a(jSONObject2.optString("funding"))), bef.a(jSONObject2.optString("country")), bef.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new on9(a, valueOf, je1Var, str2);
    }
}
