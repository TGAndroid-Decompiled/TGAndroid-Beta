package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class sw0 implements Runnable {
    public final byte a;
    public final hy0 b;

    public sw0(hy0 hy0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                kx0 kx0Var = hy0Var.c;
                if (kx0Var != null) {
                    kx0Var.b();
                }
                LaunchActivity.L();
                return;
            case 1:
                if (hy0Var.W) {
                    hy0Var.W = false;
                    kx0 kx0Var2 = hy0Var.c;
                    if (kx0Var2 != null) {
                        kx0Var2.t(false);
                    }
                }
                hy0Var.a();
                hy0Var.R = false;
                hy0Var.T = 0L;
                hy0Var.a0 = false;
                cy0 cy0Var = hy0Var.a;
                if (cy0Var != null) {
                    cy0Var.onResume();
                    hy0Var.a.reload();
                    return;
                }
                return;
            default:
                ey0 ey0Var = hy0Var.N0;
                nt0 nt0Var = hy0Var.o0;
                nt0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", nt0Var.c());
                    if (nt0Var.c()) {
                        jSONObject.put("access_requested", nt0Var.d);
                        if (nt0Var.d) {
                            if (nt0Var.e && nt0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                hy0Var.u(ey0Var, "location_checked", jSONObject);
                return;
        }
    }
}
