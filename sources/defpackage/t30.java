package defpackage;

import android.widget.FrameLayout;
public final class t30 implements Runnable {
    public final byte a;
    public final y40 b;
    public final y66 c;

    public t30(y40 y40Var, y66 y66Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = y66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y66 y66Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y66Var.v();
                y40Var.F0(1);
                return;
            case 1:
                y66Var.v();
                y40Var.F0(2);
                return;
            case 2:
                y66Var.v();
                y40Var.F0(4);
                return;
            case 3:
                y66Var.v();
                y40Var.F0(7);
                return;
            default:
                y40Var.K0(true);
                sw2.v(null, 2131753866, new x51((FrameLayout) y40Var.b, y40Var.K0), 2131624202, 36);
                y66Var.v();
                return;
        }
    }
}
