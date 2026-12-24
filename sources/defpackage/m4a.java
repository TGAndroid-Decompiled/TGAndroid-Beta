package defpackage;

import org.json.JSONObject;
public abstract class m4a {
    public static final ei3 a;

    static {
        w96 w96Var = new w96();
        ia0 ia0Var = ia0.a;
        w96Var.c(m4a.class, ia0Var);
        w96Var.c(ed0.class, ia0Var);
        a = new ei3(w96Var);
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
