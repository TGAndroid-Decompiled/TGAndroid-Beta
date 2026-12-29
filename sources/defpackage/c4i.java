package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class c4i {
    public static cc7 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = t1i.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(t1i.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        qe1 qe1Var = new qe1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, t1i.a(jSONObject2.optString("name")), t1i.a(jSONObject2.optString("address_line1")), t1i.a(jSONObject2.optString("address_line2")), t1i.a(jSONObject2.optString("address_city")), t1i.a(jSONObject2.optString("address_state")), t1i.a(jSONObject2.optString("address_zip")), t1i.a(jSONObject2.optString("address_country")), v1i.a(t1i.a(jSONObject2.optString("brand"))), t1i.a(jSONObject2.optString("last4")), t1i.a(jSONObject2.optString("fingerprint")), v1i.b(t1i.a(jSONObject2.optString("funding"))), t1i.a(jSONObject2.optString("country")), t1i.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new cc7(a, valueOf, qe1Var, str2);
    }
}
