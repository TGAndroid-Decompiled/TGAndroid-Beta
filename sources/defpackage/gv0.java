package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class gv0 implements Runnable {
    public final byte a;
    public final vw0 b;

    public gv0(vw0 vw0Var, byte b) {
        this.a = b;
        this.b = vw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                yv0 yv0Var = vw0Var.c;
                if (yv0Var != null) {
                    yv0Var.b();
                }
                LaunchActivity.L();
                return;
            case 1:
                if (vw0Var.T) {
                    vw0Var.T = false;
                    yv0 yv0Var2 = vw0Var.c;
                    if (yv0Var2 != null) {
                        yv0Var2.t(false);
                    }
                }
                vw0Var.a();
                vw0Var.O = false;
                vw0Var.Q = 0L;
                vw0Var.U = false;
                qw0 qw0Var = vw0Var.a;
                if (qw0Var != null) {
                    qw0Var.onResume();
                    vw0Var.a.reload();
                    return;
                }
                return;
            default:
                sw0 sw0Var = vw0Var.K0;
                as0 as0Var = vw0Var.l0;
                as0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", as0Var.c());
                    if (as0Var.c()) {
                        jSONObject.put("access_requested", as0Var.d);
                        if (as0Var.d) {
                            if (as0Var.e && as0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                vw0Var.u(sw0Var, "location_checked", jSONObject);
                return;
        }
    }
}
