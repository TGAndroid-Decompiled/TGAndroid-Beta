package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class kv0 implements Runnable {
    public final byte a;
    public final zw0 b;

    public kv0(zw0 zw0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                cw0 cw0Var = zw0Var.c;
                if (cw0Var != null) {
                    cw0Var.b();
                }
                LaunchActivity.K();
                return;
            case 1:
                if (zw0Var.T) {
                    zw0Var.T = false;
                    cw0 cw0Var2 = zw0Var.c;
                    if (cw0Var2 != null) {
                        cw0Var2.t(false);
                    }
                }
                zw0Var.a();
                zw0Var.O = false;
                zw0Var.Q = 0L;
                zw0Var.U = false;
                uw0 uw0Var = zw0Var.a;
                if (uw0Var != null) {
                    uw0Var.onResume();
                    zw0Var.a.reload();
                    return;
                }
                return;
            default:
                ww0 ww0Var = zw0Var.K0;
                cs0 cs0Var = zw0Var.l0;
                cs0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", cs0Var.c());
                    if (cs0Var.c()) {
                        jSONObject.put("access_requested", cs0Var.d);
                        if (cs0Var.d) {
                            if (cs0Var.e && cs0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                zw0Var.u(ww0Var, "location_checked", jSONObject);
                return;
        }
    }
}
