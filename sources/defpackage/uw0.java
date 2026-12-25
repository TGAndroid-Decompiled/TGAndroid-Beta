package defpackage;

import org.json.JSONObject;
public final class uw0 implements cxc {
    public final byte a;
    public final ly0 b;
    public final iy0 c;

    public uw0(ly0 ly0Var, iy0 iy0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = iy0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        iy0 iy0Var = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ly0Var.u(iy0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                ly0Var.u(iy0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ly0Var.u(iy0Var, "home_screen_added", null);
                    return;
                } else {
                    ly0Var.u(iy0Var, "home_screen_failed", ly0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
