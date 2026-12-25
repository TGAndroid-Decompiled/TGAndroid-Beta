package defpackage;

import org.json.JSONObject;
public final class bx0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final gy0 d;
    public final iy0 e;

    public bx0(String[] strArr, int i, gy0 gy0Var, iy0 iy0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = gy0Var;
        this.e = iy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iy0 iy0Var = this.e;
        gy0 gy0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        ly0.t(i, gy0Var, iy0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    ly0.t(i, gy0Var, iy0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
        }
    }
}
