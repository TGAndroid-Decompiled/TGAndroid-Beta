package defpackage;

import android.widget.FrameLayout;
public final class e30 implements Runnable {
    public final byte a;
    public final j40 b;
    public final h16 c;

    public e30(j40 j40Var, h16 h16Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = h16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h16 h16Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                h16Var.v();
                j40Var.F0(1);
                return;
            case 1:
                h16Var.v();
                j40Var.F0(2);
                return;
            case 2:
                h16Var.v();
                j40Var.F0(4);
                return;
            case 3:
                h16Var.v();
                j40Var.F0(7);
                return;
            default:
                j40Var.K0(true);
                eu2.v(null, 2131753866, new v41((FrameLayout) j40Var.b, j40Var.K0), 2131624202, 36);
                h16Var.v();
                return;
        }
    }
}
