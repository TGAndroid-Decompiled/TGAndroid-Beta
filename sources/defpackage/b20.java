package defpackage;

import android.widget.FrameLayout;
public final class b20 implements Runnable {
    public final byte a;
    public final g30 b;
    public final dy5 c;

    public b20(g30 g30Var, dy5 dy5Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = dy5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy5 dy5Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                dy5Var.v();
                g30Var.E0(1);
                return;
            case 1:
                dy5Var.v();
                g30Var.E0(2);
                return;
            case 2:
                dy5Var.v();
                g30Var.E0(4);
                return;
            case 3:
                dy5Var.v();
                g30Var.E0(7);
                return;
            default:
                g30Var.J0(true);
                zt2.v(null, 2131753897, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624187, 36);
                dy5Var.v();
                return;
        }
    }
}
