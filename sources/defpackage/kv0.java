package defpackage;

import org.json.JSONObject;
public final class kv0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final qw0 d;
    public final sw0 e;

    public kv0(String[] strArr, int i, qw0 qw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = qw0Var;
        this.e = sw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sw0 sw0Var = this.e;
        qw0 qw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        uw0.t(i, qw0Var, sw0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    uw0.t(i, qw0Var, sw0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
