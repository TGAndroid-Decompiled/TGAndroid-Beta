package defpackage;

import org.json.JSONObject;
public final class iv0 implements cnc {
    public final byte a;
    public final zw0 b;
    public final ww0 c;

    public iv0(zw0 zw0Var, ww0 ww0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = ww0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ww0 ww0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                zw0Var.u(ww0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                zw0Var.u(ww0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    zw0Var.u(ww0Var, "home_screen_added", null);
                    return;
                } else {
                    zw0Var.u(ww0Var, "home_screen_failed", zw0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
