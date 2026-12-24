package defpackage;

import android.widget.FrameLayout;
public final class v30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final g76 c;

    public v30(a50 a50Var, g76 g76Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = g76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g76 g76Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                g76Var.v();
                a50Var.F0(1);
                return;
            case 1:
                g76Var.v();
                a50Var.F0(2);
                return;
            case 2:
                g76Var.v();
                a50Var.F0(4);
                return;
            case 3:
                g76Var.v();
                a50Var.F0(7);
                return;
            default:
                a50Var.K0(true);
                ax2.v(null, 2131753866, new d61((FrameLayout) a50Var.b, a50Var.K0), 2131624202, 36);
                g76Var.v();
                return;
        }
    }
}
