package defpackage;

import org.json.JSONObject;
public abstract class ks9 {
    public static final do4 a;

    static {
        s06 s06Var = new s06();
        m80 m80Var = m80.a;
        s06Var.a(ks9.class, m80Var);
        s06Var.a(ib0.class, m80Var);
        a = new do4(s06Var, (byte) 10);
    }

    public static ib0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new ib0(string, string2, string3, string4, j);
    }
}
