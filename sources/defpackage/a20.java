package defpackage;

import android.widget.FrameLayout;
public final class a20 implements Runnable {
    public final byte a;
    public final f30 b;
    public final cy5 c;

    public a20(f30 f30Var, cy5 cy5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = cy5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cy5 cy5Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                cy5Var.v();
                f30Var.E0(1);
                return;
            case 1:
                cy5Var.v();
                f30Var.E0(2);
                return;
            case 2:
                cy5Var.v();
                f30Var.E0(4);
                return;
            case 3:
                cy5Var.v();
                f30Var.E0(7);
                return;
            default:
                f30Var.J0(true);
                wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624187, 36);
                cy5Var.v();
                return;
        }
    }
}
