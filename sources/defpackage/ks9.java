package defpackage;

import org.json.JSONObject;
public abstract class ks9 {
    public static final co4 a;

    static {
        r06 r06Var = new r06();
        l80 l80Var = l80.a;
        r06Var.a(ks9.class, l80Var);
        r06Var.a(hb0.class, l80Var);
        a = new co4(r06Var, (byte) 10);
    }

    public static hb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new hb0(string, string2, string3, string4, j);
    }
}
