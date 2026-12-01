package defpackage;

import org.json.JSONObject;
public abstract class pr9 {
    public static final th4 a;

    static {
        wz5 wz5Var = new wz5();
        y70 y70Var = y70.a;
        wz5Var.a(pr9.class, y70Var);
        wz5Var.a(ua0.class, y70Var);
        a = new th4(wz5Var, (byte) 12);
    }

    public static ua0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new ua0(string, string2, string3, string4, j);
    }
}
