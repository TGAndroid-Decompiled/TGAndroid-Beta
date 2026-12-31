package defpackage;

import org.json.JSONObject;
public final class fv0 implements yjf {
    public final byte a;
    public final ww0 b;
    public final uw0 c;

    public fv0(ww0 ww0Var, uw0 uw0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = uw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uw0 uw0Var = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                ww0Var.u(uw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                ww0Var.u(uw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ww0Var.u(uw0Var, "home_screen_added", null);
                    return;
                } else {
                    ww0Var.u(uw0Var, "home_screen_failed", ww0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
