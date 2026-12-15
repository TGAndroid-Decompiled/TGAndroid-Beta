package defpackage;

import org.json.JSONObject;
public abstract class aw9 {
    public static final xl4 a;

    static {
        k36 k36Var = new k36();
        x80 x80Var = x80.a;
        k36Var.a(aw9.class, x80Var);
        k36Var.a(tb0.class, x80Var);
        a = new xl4(k36Var, (byte) 12);
    }

    public static tb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new tb0(string, string2, string3, string4, j);
    }
}
