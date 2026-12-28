package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class sv0 implements Runnable {
    public final byte a;
    public final hx0 b;

    public sv0(hx0 hx0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                kw0 kw0Var = hx0Var.c;
                if (kw0Var != null) {
                    kw0Var.j();
                }
                LaunchActivity.L();
                return;
            case 1:
                if (hx0Var.W) {
                    hx0Var.W = false;
                    kw0 kw0Var2 = hx0Var.c;
                    if (kw0Var2 != null) {
                        kw0Var2.k0(false);
                    }
                }
                hx0Var.a();
                hx0Var.R = false;
                hx0Var.T = 0L;
                hx0Var.a0 = false;
                cx0 cx0Var = hx0Var.a;
                if (cx0Var != null) {
                    cx0Var.onResume();
                    hx0Var.a.reload();
                    return;
                }
                return;
            default:
                ex0 ex0Var = hx0Var.N0;
                ps0 ps0Var = hx0Var.o0;
                ps0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", ps0Var.c());
                    if (ps0Var.c()) {
                        jSONObject.put("access_requested", ps0Var.d);
                        if (ps0Var.d) {
                            if (ps0Var.e && ps0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                hx0Var.u(ex0Var, "location_checked", jSONObject);
                return;
        }
    }
}
