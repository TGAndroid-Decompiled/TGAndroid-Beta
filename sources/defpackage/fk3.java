package defpackage;

import android.view.View;
public final class fk3 {
    public final byte a;
    public final gk3 b;
    public final View c;

    public fk3(gk3 gk3Var, View view, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof mi3) {
                    gk3Var.P0.F0.i((mi3) view, false);
                    if (z) {
                        ol.e3(new rc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof mi3) {
                    gk3Var.P0.F0.i((mi3) view, false);
                    if (z) {
                        ol.e3(new rc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
