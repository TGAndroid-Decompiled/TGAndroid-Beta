package defpackage;

import android.widget.FrameLayout;
public final class a20 implements Runnable {
    public final byte a;
    public final f30 b;
    public final by5 c;

    public a20(f30 f30Var, by5 by5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = by5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        by5 by5Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                by5Var.v();
                f30Var.E0(1);
                return;
            case 1:
                by5Var.v();
                f30Var.E0(2);
                return;
            case 2:
                by5Var.v();
                f30Var.E0(4);
                return;
            case 3:
                by5Var.v();
                f30Var.E0(7);
                return;
            default:
                f30Var.J0(true);
                wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624187, 36);
                by5Var.v();
                return;
        }
    }
}
