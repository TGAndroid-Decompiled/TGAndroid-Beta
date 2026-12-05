package defpackage;

import android.widget.FrameLayout;
public final class b20 implements Runnable {
    public final byte a;
    public final g30 b;
    public final ny5 c;

    public b20(g30 g30Var, ny5 ny5Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = ny5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ny5 ny5Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                ny5Var.v();
                g30Var.E0(1);
                return;
            case 1:
                ny5Var.v();
                g30Var.E0(2);
                return;
            case 2:
                ny5Var.v();
                g30Var.E0(4);
                return;
            case 3:
                ny5Var.v();
                g30Var.E0(7);
                return;
            default:
                g30Var.J0(true);
                zt2.u(null, 2131753897, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624187, 36);
                ny5Var.v();
                return;
        }
    }
}
