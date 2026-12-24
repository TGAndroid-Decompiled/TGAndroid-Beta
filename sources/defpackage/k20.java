package defpackage;

import android.widget.FrameLayout;
public final class k20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final g16 c;

    public k20(p30 p30Var, g16 g16Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = g16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                g16Var.v();
                p30Var.F0(1);
                return;
            case 1:
                g16Var.v();
                p30Var.F0(2);
                return;
            case 2:
                g16Var.v();
                p30Var.F0(4);
                return;
            case 3:
                g16Var.v();
                p30Var.F0(7);
                return;
            default:
                p30Var.K0(true);
                xu2.u(null, 2131753898, new j41((FrameLayout) p30Var.b, p30Var.H0), 2131624189, 36);
                g16Var.v();
                return;
        }
    }
}
