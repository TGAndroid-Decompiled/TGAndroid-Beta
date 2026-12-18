package defpackage;

import android.view.View;
public final class pn3 {
    public final byte a;
    public final qn3 b;
    public final View c;

    public pn3(qn3 qn3Var, View view, byte b) {
        this.a = b;
        this.b = qn3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        qn3 qn3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof yl3) {
                    qn3Var.S0.I0.i((yl3) view, false);
                    if (z) {
                        cm.g3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (view instanceof yl3) {
                    qn3Var.S0.I0.i((yl3) view, false);
                    if (z) {
                        cm.g3(new vc((byte) 28), 500L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
