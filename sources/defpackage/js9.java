package defpackage;

import org.json.JSONObject;
public abstract class js9 {
    public static final bo4 a;

    static {
        q06 q06Var = new q06();
        l80 l80Var = l80.a;
        q06Var.a(js9.class, l80Var);
        q06Var.a(hb0.class, l80Var);
        a = new bo4(q06Var, (byte) 10);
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
