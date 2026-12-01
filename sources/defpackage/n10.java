package defpackage;

import android.widget.FrameLayout;
public final class n10 implements Runnable {
    public final byte a;
    public final s20 b;
    public final hx5 c;

    public n10(s20 s20Var, hx5 hx5Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = hx5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hx5 hx5Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                hx5Var.v();
                s20Var.E0(1);
                return;
            case 1:
                hx5Var.v();
                s20Var.E0(2);
                return;
            case 2:
                hx5Var.v();
                s20Var.E0(4);
                return;
            case 3:
                hx5Var.v();
                s20Var.E0(7);
                return;
            default:
                s20Var.J0(true);
                et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, s20Var.H0), 2131624187, 36);
                hx5Var.v();
                return;
        }
    }
}
