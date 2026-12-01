package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class nu0 implements Runnable {
    public final byte a;
    public final cw0 b;

    public nu0(cw0 cw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                gv0 gv0Var = cw0Var.c;
                if (gv0Var != null) {
                    gv0Var.b();
                }
                LaunchActivity.K();
                return;
            case 1:
                if (cw0Var.T) {
                    cw0Var.T = false;
                    gv0 gv0Var2 = cw0Var.c;
                    if (gv0Var2 != null) {
                        gv0Var2.t(false);
                    }
                }
                cw0Var.a();
                cw0Var.O = false;
                cw0Var.Q = 0L;
                cw0Var.U = false;
                yv0 yv0Var = cw0Var.a;
                if (yv0Var != null) {
                    yv0Var.onResume();
                    cw0Var.a.reload();
                    return;
                }
                return;
            default:
                aw0 aw0Var = cw0Var.K0;
                er0 er0Var = cw0Var.l0;
                er0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", er0Var.c());
                    if (er0Var.c()) {
                        jSONObject.put("access_requested", er0Var.d);
                        if (er0Var.d) {
                            if (er0Var.e && er0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                cw0Var.u(aw0Var, "location_checked", jSONObject);
                return;
        }
    }
}
