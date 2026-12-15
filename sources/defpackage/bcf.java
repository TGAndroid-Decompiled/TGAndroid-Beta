package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class bcf {
    public static ym9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = haf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(haf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, haf.a(jSONObject2.optString("name")), haf.a(jSONObject2.optString("address_line1")), haf.a(jSONObject2.optString("address_line2")), haf.a(jSONObject2.optString("address_city")), haf.a(jSONObject2.optString("address_state")), haf.a(jSONObject2.optString("address_zip")), haf.a(jSONObject2.optString("address_country")), kaf.a(haf.a(jSONObject2.optString("brand"))), haf.a(jSONObject2.optString("last4")), haf.a(jSONObject2.optString("fingerprint")), kaf.b(haf.a(jSONObject2.optString("funding"))), haf.a(jSONObject2.optString("country")), haf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ym9(a, valueOf, ne1Var, str2);
    }
}
