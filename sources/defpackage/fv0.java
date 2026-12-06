package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class fv0 implements Runnable {
    public final byte a;
    public final uw0 b;

    public fv0(uw0 uw0Var, byte b) {
        this.a = b;
        this.b = uw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                yv0 yv0Var = uw0Var.c;
                if (yv0Var != null) {
                    yv0Var.b();
                }
                LaunchActivity.K();
                return;
            case 1:
                if (uw0Var.T) {
                    uw0Var.T = false;
                    yv0 yv0Var2 = uw0Var.c;
                    if (yv0Var2 != null) {
                        yv0Var2.t(false);
                    }
                }
                uw0Var.a();
                uw0Var.O = false;
                uw0Var.Q = 0L;
                uw0Var.U = false;
                qw0 qw0Var = uw0Var.a;
                if (qw0Var != null) {
                    qw0Var.onResume();
                    uw0Var.a.reload();
                    return;
                }
                return;
            default:
                sw0 sw0Var = uw0Var.K0;
                wr0 wr0Var = uw0Var.l0;
                wr0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", wr0Var.c());
                    if (wr0Var.c()) {
                        jSONObject.put("access_requested", wr0Var.d);
                        if (wr0Var.d) {
                            if (wr0Var.e && wr0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                uw0Var.u(sw0Var, "location_checked", jSONObject);
                return;
        }
    }
}
