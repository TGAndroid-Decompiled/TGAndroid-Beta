package defpackage;

import android.widget.FrameLayout;
public final class k20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final uz5 c;

    public k20(p30 p30Var, uz5 uz5Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = uz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz5 uz5Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                uz5Var.v();
                p30Var.E0(1);
                return;
            case 1:
                uz5Var.v();
                p30Var.E0(2);
                return;
            case 2:
                uz5Var.v();
                p30Var.E0(4);
                return;
            case 3:
                uz5Var.v();
                p30Var.E0(7);
                return;
            default:
                p30Var.J0(true);
                ku2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                uz5Var.v();
                return;
        }
    }
}
