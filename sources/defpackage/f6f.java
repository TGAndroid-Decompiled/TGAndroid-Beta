package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class f6f {
    public static is9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = e5f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(e5f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        nd1 nd1Var = new nd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, e5f.a(jSONObject2.optString("name")), e5f.a(jSONObject2.optString("address_line1")), e5f.a(jSONObject2.optString("address_line2")), e5f.a(jSONObject2.optString("address_city")), e5f.a(jSONObject2.optString("address_state")), e5f.a(jSONObject2.optString("address_zip")), e5f.a(jSONObject2.optString("address_country")), i5f.a(e5f.a(jSONObject2.optString("brand"))), e5f.a(jSONObject2.optString("last4")), e5f.a(jSONObject2.optString("fingerprint")), i5f.b(e5f.a(jSONObject2.optString("funding"))), e5f.a(jSONObject2.optString("country")), e5f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new is9(a, valueOf, nd1Var, str2);
    }
}
