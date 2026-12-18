package defpackage;

import android.widget.FrameLayout;
public final class u20 implements Runnable {
    public final byte a;
    public final z30 b;
    public final y56 c;

    public u20(z30 z30Var, y56 y56Var, byte b) {
        this.a = b;
        this.b = z30Var;
        this.c = y56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y56 y56Var = this.c;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                y56Var.v();
                z30Var.E0(1);
                return;
            case 1:
                y56Var.v();
                z30Var.E0(2);
                return;
            case 2:
                y56Var.v();
                z30Var.E0(4);
                return;
            case 3:
                y56Var.v();
                z30Var.E0(7);
                return;
            default:
                z30Var.J0(true);
                xv2.v(null, 2131753898, new d51((FrameLayout) z30Var.b, z30Var.K0), 2131624201, 36);
                y56Var.v();
                return;
        }
    }
}
