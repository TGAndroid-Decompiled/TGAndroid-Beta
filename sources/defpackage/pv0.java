package defpackage;

import org.json.JSONObject;
public final class pv0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final vw0 d;
    public final xw0 e;

    public pv0(String[] strArr, int i, vw0 vw0Var, xw0 xw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = vw0Var;
        this.e = xw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xw0 xw0Var = this.e;
        vw0 vw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        zw0.t(i, vw0Var, xw0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    zw0.t(i, vw0Var, xw0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
