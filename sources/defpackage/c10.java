package defpackage;

import android.widget.FrameLayout;
public final class c10 implements Runnable {
    public final byte a;
    public final i20 b;
    public final jw5 c;

    public c10(i20 i20Var, jw5 jw5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = jw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jw5 jw5Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                jw5Var.v();
                i20Var.K0(1);
                return;
            case 1:
                jw5Var.v();
                i20Var.K0(2);
                return;
            case 2:
                jw5Var.v();
                i20Var.K0(4);
                return;
            case 3:
                jw5Var.v();
                i20Var.K0(7);
                return;
            default:
                i20Var.P0(true);
                ls2.u(null, 2131753897, new e31((FrameLayout) i20Var.b, i20Var.J0), 2131624187, 36);
                jw5Var.v();
                return;
        }
    }
}
