package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ol3 implements Runnable {
    public final byte a;
    public final zl3 b;

    public ol3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                zl3Var.p(true, false);
                return;
            case 1:
                pr5 pr5Var = zl3Var.N;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                zl3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                zl3Var.c();
                return;
        }
    }
}
