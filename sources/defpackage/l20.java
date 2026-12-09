package defpackage;

import android.widget.FrameLayout;
public final class l20 implements Runnable {
    public final byte a;
    public final q30 b;
    public final wz5 c;

    public l20(q30 q30Var, wz5 wz5Var, byte b) {
        this.a = b;
        this.b = q30Var;
        this.c = wz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wz5 wz5Var = this.c;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                wz5Var.v();
                q30Var.E0(1);
                return;
            case 1:
                wz5Var.v();
                q30Var.E0(2);
                return;
            case 2:
                wz5Var.v();
                q30Var.E0(4);
                return;
            case 3:
                wz5Var.v();
                q30Var.E0(7);
                return;
            default:
                q30Var.J0(true);
                lu2.u(null, 2131753897, new m41((FrameLayout) q30Var.b, q30Var.H0), 2131624188, 36);
                wz5Var.v();
                return;
        }
    }
}
