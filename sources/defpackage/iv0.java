package defpackage;

import org.json.JSONObject;
public final class iv0 implements glc {
    public final byte a;
    public final zw0 b;
    public final xw0 c;

    public iv0(zw0 zw0Var, xw0 xw0Var, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = xw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xw0 xw0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                zw0Var.u(xw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                zw0Var.u(xw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    zw0Var.u(xw0Var, "home_screen_added", null);
                    return;
                } else {
                    zw0Var.u(xw0Var, "home_screen_failed", zw0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
