package defpackage;

import org.json.JSONObject;
public abstract class jp9 {
    public static final hk4 a;

    static {
        wx5 wx5Var = new wx5();
        o70 o70Var = o70.a;
        wx5Var.a(jp9.class, o70Var);
        wx5Var.a(ka0.class, o70Var);
        a = new hk4(wx5Var, (byte) 10);
    }

    public static ka0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new ka0(string, string2, string3, string4, j);
    }
}
