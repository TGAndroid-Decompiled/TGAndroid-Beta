package defpackage;

import android.widget.FrameLayout;
public final class n10 implements Runnable {
    public final byte a;
    public final s20 b;
    public final ix5 c;

    public n10(s20 s20Var, ix5 ix5Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = ix5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix5 ix5Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                ix5Var.v();
                s20Var.E0(1);
                return;
            case 1:
                ix5Var.v();
                s20Var.E0(2);
                return;
            case 2:
                ix5Var.v();
                s20Var.E0(4);
                return;
            case 3:
                ix5Var.v();
                s20Var.E0(7);
                return;
            default:
                s20Var.J0(true);
                et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, s20Var.H0), 2131624187, 36);
                ix5Var.v();
                return;
        }
    }
}
