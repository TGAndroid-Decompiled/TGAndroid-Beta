package defpackage;

import org.json.JSONObject;
public final class ev0 implements cqc {
    public final byte a;
    public final vw0 b;
    public final sw0 c;

    public ev0(vw0 vw0Var, sw0 sw0Var, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = sw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sw0 sw0Var = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                vw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                vw0Var.u(sw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    vw0Var.u(sw0Var, "home_screen_added", null);
                    return;
                } else {
                    vw0Var.u(sw0Var, "home_screen_failed", vw0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
