package defpackage;

import android.view.View;
public final class pl3 {
    public final byte a;
    public final ql3 b;
    public final View c;

    public pl3(ql3 ql3Var, View view, byte b) {
        this.a = b;
        this.b = ql3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof yj3) {
                    ql3Var.S0.I0.i((yj3) view, false);
                    if (z) {
                        nm.i3(new sd((byte) 27), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof yj3) {
                    ql3Var.S0.I0.i((yj3) view, false);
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
