package defpackage;

import org.json.JSONObject;
public final class su0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final yv0 d;
    public final aw0 e;

    public su0(String[] strArr, int i, yv0 yv0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = yv0Var;
        this.e = aw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aw0 aw0Var = this.e;
        yv0 yv0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        cw0.t(i, yv0Var, aw0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    cw0.t(i, yv0Var, aw0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
        }
    }
}
