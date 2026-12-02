package defpackage;

import org.json.JSONObject;
public final class ev0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final kw0 d;
    public final mw0 e;

    public ev0(String[] strArr, int i, kw0 kw0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = kw0Var;
        this.e = mw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mw0 mw0Var = this.e;
        kw0 kw0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        ow0.t(i, kw0Var, mw0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    ow0.t(i, kw0Var, mw0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
