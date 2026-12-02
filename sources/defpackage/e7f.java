package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class e7f {
    public static ys9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = d6f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(d6f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        zd1 zd1Var = new zd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, d6f.a(jSONObject2.optString("name")), d6f.a(jSONObject2.optString("address_line1")), d6f.a(jSONObject2.optString("address_line2")), d6f.a(jSONObject2.optString("address_city")), d6f.a(jSONObject2.optString("address_state")), d6f.a(jSONObject2.optString("address_zip")), d6f.a(jSONObject2.optString("address_country")), h6f.a(d6f.a(jSONObject2.optString("brand"))), d6f.a(jSONObject2.optString("last4")), d6f.a(jSONObject2.optString("fingerprint")), h6f.b(d6f.a(jSONObject2.optString("funding"))), d6f.a(jSONObject2.optString("country")), d6f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ys9(a, valueOf, zd1Var, str2);
    }
}
