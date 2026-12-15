package defpackage;

import org.json.JSONObject;
public final class pv0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final uw0 d;
    public final ww0 e;

    public pv0(String[] strArr, int i, uw0 uw0Var, ww0 ww0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = uw0Var;
        this.e = ww0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ww0 ww0Var = this.e;
        uw0 uw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        zw0.t(i, uw0Var, ww0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    zw0.t(i, uw0Var, ww0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
