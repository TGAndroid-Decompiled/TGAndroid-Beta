package defpackage;

import android.view.View;
public final class oj3 {
    public final byte a;
    public final pj3 b;
    public final View c;

    public oj3(pj3 pj3Var, View view, byte b) {
        this.a = b;
        this.b = pj3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof xh3) {
                    pj3Var.P0.F0.i((xh3) view, false);
                    if (z) {
                        hm.d3(new kd((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof xh3) {
                    pj3Var.P0.F0.i((xh3) view, false);
                    if (z) {
                        hm.d3(new kd((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
