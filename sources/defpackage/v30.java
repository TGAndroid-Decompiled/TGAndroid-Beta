package defpackage;

import android.widget.FrameLayout;
public final class v30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final d76 c;

    public v30(a50 a50Var, d76 d76Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = d76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d76 d76Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                d76Var.v();
                a50Var.F0(1);
                return;
            case 1:
                d76Var.v();
                a50Var.F0(2);
                return;
            case 2:
                d76Var.v();
                a50Var.F0(4);
                return;
            case 3:
                d76Var.v();
                a50Var.F0(7);
                return;
            default:
                a50Var.K0(true);
                yw2.v(null, 2131753866, new b61((FrameLayout) a50Var.b, a50Var.K0), 2131624202, 36);
                d76Var.v();
                return;
        }
    }
}
