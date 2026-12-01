package defpackage;

import org.json.JSONObject;
public final class lu0 implements phc {
    public final byte a;
    public final cw0 b;
    public final aw0 c;

    public lu0(cw0 cw0Var, aw0 aw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        aw0 aw0Var = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                cw0Var.u(aw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                cw0Var.u(aw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    cw0Var.u(aw0Var, "home_screen_added", null);
                    return;
                } else {
                    cw0Var.u(aw0Var, "home_screen_failed", cw0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
