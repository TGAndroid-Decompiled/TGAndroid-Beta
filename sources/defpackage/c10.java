package defpackage;

import android.widget.FrameLayout;
public final class c10 implements Runnable {
    public final byte a;
    public final i20 b;
    public final gv5 c;

    public c10(i20 i20Var, gv5 gv5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = gv5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gv5 gv5Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                gv5Var.v();
                i20Var.K0(1);
                return;
            case 1:
                gv5Var.v();
                i20Var.K0(2);
                return;
            case 2:
                gv5Var.v();
                i20Var.K0(4);
                return;
            case 3:
                gv5Var.v();
                i20Var.K0(7);
                return;
            default:
                i20Var.P0(true);
                ks2.v(null, 2131753897, new e31((FrameLayout) i20Var.b, i20Var.J0), 2131624187, 36);
                gv5Var.v();
                return;
        }
    }
}
