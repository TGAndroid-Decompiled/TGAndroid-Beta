package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class av0 implements Runnable {
    public final byte a;
    public final pw0 b;

    public av0(pw0 pw0Var, byte b) {
        this.a = b;
        this.b = pw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                tv0 tv0Var = pw0Var.c;
                if (tv0Var != null) {
                    tv0Var.b();
                }
                LaunchActivity.K();
                return;
            case 1:
                if (pw0Var.T) {
                    pw0Var.T = false;
                    tv0 tv0Var2 = pw0Var.c;
                    if (tv0Var2 != null) {
                        tv0Var2.t(false);
                    }
                }
                pw0Var.a();
                pw0Var.O = false;
                pw0Var.Q = 0L;
                pw0Var.U = false;
                lw0 lw0Var = pw0Var.a;
                if (lw0Var != null) {
                    lw0Var.onResume();
                    pw0Var.a.reload();
                    return;
                }
                return;
            default:
                nw0 nw0Var = pw0Var.K0;
                rr0 rr0Var = pw0Var.l0;
                rr0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", rr0Var.c());
                    if (rr0Var.c()) {
                        jSONObject.put("access_requested", rr0Var.d);
                        if (rr0Var.d) {
                            if (rr0Var.e && rr0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                pw0Var.u(nw0Var, "location_checked", jSONObject);
                return;
        }
    }
}
