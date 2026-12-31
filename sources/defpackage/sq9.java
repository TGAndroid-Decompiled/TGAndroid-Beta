package defpackage;

import org.json.JSONObject;
public abstract class sq9 {
    public static final bn3 a;

    static {
        h06 h06Var = new h06();
        l90 l90Var = l90.a;
        h06Var.a(sq9.class, l90Var);
        h06Var.a(hc0.class, l90Var);
        a = new bn3(h06Var, (byte) 14);
    }

    public static hc0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new hc0(string, string2, string3, string4, j);
    }
}
