package defpackage;

import org.json.JSONObject;
public abstract class ux9 {
    public static final pr4 a;

    static {
        v36 v36Var = new v36();
        x80 x80Var = x80.a;
        v36Var.a(ux9.class, x80Var);
        v36Var.a(tb0.class, x80Var);
        a = new pr4(v36Var, (byte) 10);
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
