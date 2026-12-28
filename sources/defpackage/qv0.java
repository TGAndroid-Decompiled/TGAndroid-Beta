package defpackage;

import org.json.JSONObject;
public final class qv0 implements d8f {
    public final byte a;
    public final hx0 b;
    public final ex0 c;

    public qv0(hx0 hx0Var, ex0 ex0Var, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = ex0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ex0 ex0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                hx0Var.u(ex0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                hx0Var.u(ex0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    hx0Var.u(ex0Var, "home_screen_added", null);
                    return;
                } else {
                    hx0Var.u(ex0Var, "home_screen_failed", hx0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
