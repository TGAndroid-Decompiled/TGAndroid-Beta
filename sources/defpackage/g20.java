package defpackage;

import android.widget.FrameLayout;
public final class g20 implements Runnable {
    public final byte a;
    public final l30 b;
    public final sy5 c;

    public g20(l30 l30Var, sy5 sy5Var, byte b) {
        this.a = b;
        this.b = l30Var;
        this.c = sy5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy5 sy5Var = this.c;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                sy5Var.v();
                l30Var.E0(1);
                return;
            case 1:
                sy5Var.v();
                l30Var.E0(2);
                return;
            case 2:
                sy5Var.v();
                l30Var.E0(4);
                return;
            case 3:
                sy5Var.v();
                l30Var.E0(7);
                return;
            default:
                l30Var.J0(true);
                gu2.u(null, 2131753897, new h41((FrameLayout) l30Var.b, l30Var.H0), 2131624188, 36);
                sy5Var.v();
                return;
        }
    }
}
