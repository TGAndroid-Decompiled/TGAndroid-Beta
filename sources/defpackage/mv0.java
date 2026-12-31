package defpackage;

import org.json.JSONObject;
public final class mv0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final sw0 d;
    public final uw0 e;

    public mv0(String[] strArr, int i, sw0 sw0Var, uw0 uw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = sw0Var;
        this.e = uw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uw0 uw0Var = this.e;
        sw0 sw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        ww0.t(i, sw0Var, uw0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    ww0.t(i, sw0Var, uw0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
