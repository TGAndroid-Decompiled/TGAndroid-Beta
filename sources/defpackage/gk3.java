package defpackage;

import android.view.View;
public final class gk3 {
    public final byte a;
    public final hk3 b;
    public final View c;

    public gk3(hk3 hk3Var, View view, byte b) {
        this.a = b;
        this.b = hk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        hk3 hk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ni3) {
                    hk3Var.P0.F0.i((ni3) view, false);
                    if (z) {
                        pl.f3(new sc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof ni3) {
                    hk3Var.P0.F0.i((ni3) view, false);
                    if (z) {
                        pl.f3(new sc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
