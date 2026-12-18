package defpackage;

import org.json.JSONObject;
public final class dw0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final ix0 d;
    public final kx0 e;

    public dw0(String[] strArr, int i, ix0 ix0Var, kx0 kx0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = ix0Var;
        this.e = kx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kx0 kx0Var = this.e;
        ix0 ix0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        nx0.t(i, ix0Var, kx0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    nx0.t(i, ix0Var, kx0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
