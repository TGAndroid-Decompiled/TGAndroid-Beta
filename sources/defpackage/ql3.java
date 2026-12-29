package defpackage;

import android.view.View;
public final class ql3 {
    public final byte a;
    public final rl3 b;
    public final View c;

    public ql3(rl3 rl3Var, View view, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof zj3) {
                    rl3Var.S0.I0.i((zj3) view, false);
                    if (z) {
                        nm.i3(new sd((byte) 27), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof zj3) {
                    rl3Var.S0.I0.i((zj3) view, false);
                    if (z) {
                        nm.i3(new sd((byte) 27), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
