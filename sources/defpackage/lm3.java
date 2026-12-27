package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class lm3 implements Runnable {
    public final byte a;
    public final xm3 b;

    public lm3(xm3 xm3Var, byte b) {
        this.a = b;
        this.b = xm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm3 xm3Var = this.b;
        switch (b) {
            case 0:
                xm3Var.p(true, false);
                return;
            case 1:
                ns5 ns5Var = xm3Var.N;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                xm3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                xm3Var.c();
                return;
        }
    }
}
