package defpackage;

import org.json.JSONObject;
public abstract class l3a {
    public static final ci3 a;

    static {
        t96 t96Var = new t96();
        ia0 ia0Var = ia0.a;
        t96Var.c(l3a.class, ia0Var);
        t96Var.c(ed0.class, ia0Var);
        a = new ci3(t96Var);
    }

    public static ed0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new ed0(string, string2, string3, string4, j);
    }
}
