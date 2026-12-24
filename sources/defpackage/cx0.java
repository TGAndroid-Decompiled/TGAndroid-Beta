package defpackage;

import org.json.JSONObject;
public final class cx0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final hy0 d;
    public final jy0 e;

    public cx0(String[] strArr, int i, hy0 hy0Var, jy0 jy0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = hy0Var;
        this.e = jy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy0 jy0Var = this.e;
        hy0 hy0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        my0.t(i, hy0Var, jy0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    my0.t(i, hy0Var, jy0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
