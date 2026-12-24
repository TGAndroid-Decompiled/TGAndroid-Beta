package defpackage;

import android.view.View;
public final class uo3 {
    public final byte a;
    public final vo3 b;
    public final View c;

    public uo3(vo3 vo3Var, View view, byte b) {
        this.a = b;
        this.b = vo3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        vo3 vo3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof dn3) {
                    vo3Var.S0.I0.i((dn3) view, false);
                    if (z) {
                        cn.h3(new wd((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof dn3) {
                    vo3Var.S0.I0.i((dn3) view, false);
                    if (z) {
                        cn.h3(new wd((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
