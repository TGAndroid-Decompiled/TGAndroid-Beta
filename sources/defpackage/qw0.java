package defpackage;

import org.json.JSONObject;
public final class qw0 implements qhe {
    public final byte a;
    public final hy0 b;
    public final ey0 c;

    public qw0(hy0 hy0Var, ey0 ey0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = ey0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ey0 ey0Var = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                hy0Var.u(ey0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                hy0Var.u(ey0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    hy0Var.u(ey0Var, "home_screen_added", null);
                    return;
                } else {
                    hy0Var.u(ey0Var, "home_screen_failed", hy0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
