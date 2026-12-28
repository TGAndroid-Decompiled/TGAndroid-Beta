package defpackage;

import android.widget.FrameLayout;
public final class e30 implements Runnable {
    public final byte a;
    public final j40 b;
    public final g16 c;

    public e30(j40 j40Var, g16 g16Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = g16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                g16Var.v();
                j40Var.F0(1);
                return;
            case 1:
                g16Var.v();
                j40Var.F0(2);
                return;
            case 2:
                g16Var.v();
                j40Var.F0(4);
                return;
            case 3:
                g16Var.v();
                j40Var.F0(7);
                return;
            default:
                j40Var.K0(true);
                du2.v(null, 2131753866, new u41((FrameLayout) j40Var.b, j40Var.K0), 2131624202, 36);
                g16Var.v();
                return;
        }
    }
}
