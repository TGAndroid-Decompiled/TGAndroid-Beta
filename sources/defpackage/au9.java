package defpackage;

import org.json.JSONObject;
public abstract class au9 {
    public static final kt4 a;

    static {
        g16 g16Var = new g16();
        r80 r80Var = r80.a;
        g16Var.a(au9.class, r80Var);
        g16Var.a(nb0.class, r80Var);
        a = new kt4(g16Var, (byte) 8);
    }

    public static nb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new nb0(string, string2, string3, string4, j);
    }
}
