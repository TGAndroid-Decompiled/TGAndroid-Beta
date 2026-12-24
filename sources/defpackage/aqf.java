package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class aqf {
    public static xh8 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = ynf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(ynf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        eg1 eg1Var = new eg1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, ynf.a(jSONObject2.optString("name")), ynf.a(jSONObject2.optString("address_line1")), ynf.a(jSONObject2.optString("address_line2")), ynf.a(jSONObject2.optString("address_city")), ynf.a(jSONObject2.optString("address_state")), ynf.a(jSONObject2.optString("address_zip")), ynf.a(jSONObject2.optString("address_country")), aof.a(ynf.a(jSONObject2.optString("brand"))), ynf.a(jSONObject2.optString("last4")), ynf.a(jSONObject2.optString("fingerprint")), aof.b(ynf.a(jSONObject2.optString("funding"))), ynf.a(jSONObject2.optString("country")), ynf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new xh8(a, valueOf, eg1Var, str2);
    }
}
