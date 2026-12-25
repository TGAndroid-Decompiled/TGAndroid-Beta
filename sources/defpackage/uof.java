package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class uof {
    public static xg8 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = qmf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(qmf.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        cg1 cg1Var = new cg1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, qmf.a(jSONObject2.optString("name")), qmf.a(jSONObject2.optString("address_line1")), qmf.a(jSONObject2.optString("address_line2")), qmf.a(jSONObject2.optString("address_city")), qmf.a(jSONObject2.optString("address_state")), qmf.a(jSONObject2.optString("address_zip")), qmf.a(jSONObject2.optString("address_country")), smf.a(qmf.a(jSONObject2.optString("brand"))), qmf.a(jSONObject2.optString("last4")), qmf.a(jSONObject2.optString("fingerprint")), smf.b(qmf.a(jSONObject2.optString("funding"))), qmf.a(jSONObject2.optString("country")), qmf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new xg8(a, valueOf, cg1Var, str2);
    }
}
