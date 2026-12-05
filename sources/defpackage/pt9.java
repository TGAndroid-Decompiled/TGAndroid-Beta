package defpackage;

import org.json.JSONObject;
public abstract class pt9 {
    public static final yi4 a;

    static {
        b16 b16Var = new b16();
        m80 m80Var = m80.a;
        b16Var.a(pt9.class, m80Var);
        b16Var.a(ib0.class, m80Var);
        a = new yi4(b16Var, (byte) 12);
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
