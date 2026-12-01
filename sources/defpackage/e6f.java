package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class e6f {
    public static gs9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = d5f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(d5f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        nd1 nd1Var = new nd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, d5f.a(jSONObject2.optString("name")), d5f.a(jSONObject2.optString("address_line1")), d5f.a(jSONObject2.optString("address_line2")), d5f.a(jSONObject2.optString("address_city")), d5f.a(jSONObject2.optString("address_state")), d5f.a(jSONObject2.optString("address_zip")), d5f.a(jSONObject2.optString("address_country")), h5f.a(d5f.a(jSONObject2.optString("brand"))), d5f.a(jSONObject2.optString("last4")), d5f.a(jSONObject2.optString("fingerprint")), h5f.b(d5f.a(jSONObject2.optString("funding"))), d5f.a(jSONObject2.optString("country")), d5f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new gs9(a, valueOf, nd1Var, str2);
    }
}
