package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class hv0 implements Runnable {
    public final byte a;
    public final ww0 b;

    public hv0(ww0 ww0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                aw0 aw0Var = ww0Var.c;
                if (aw0Var != null) {
                    aw0Var.e();
                }
                LaunchActivity.L();
                return;
            case 1:
                if (ww0Var.W) {
                    ww0Var.W = false;
                    aw0 aw0Var2 = ww0Var.c;
                    if (aw0Var2 != null) {
                        aw0Var2.P(false);
                    }
                }
                ww0Var.a();
                ww0Var.R = false;
                ww0Var.T = 0L;
                ww0Var.a0 = false;
                sw0 sw0Var = ww0Var.a;
                if (sw0Var != null) {
                    sw0Var.onResume();
                    ww0Var.a.reload();
                    return;
                }
                return;
            default:
                uw0 uw0Var = ww0Var.N0;
                gs0 gs0Var = ww0Var.o0;
                gs0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", gs0Var.c());
                    if (gs0Var.c()) {
                        jSONObject.put("access_requested", gs0Var.d);
                        if (gs0Var.d) {
                            if (gs0Var.e && gs0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                ww0Var.u(uw0Var, "location_checked", jSONObject);
                return;
        }
    }
}
