package defpackage;

import org.json.JSONObject;
public final class dv0 implements mkc {
    public final byte a;
    public final uw0 b;
    public final sw0 c;

    public dv0(uw0 uw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = sw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sw0 sw0Var = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                uw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                uw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    uw0Var.u(sw0Var, "home_screen_added", null);
                    return;
                } else {
                    uw0Var.u(sw0Var, "home_screen_failed", uw0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
