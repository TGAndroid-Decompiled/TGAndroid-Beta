package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class di3 implements Runnable {
    public final byte a;
    public final oi3 b;

    public di3(oi3 oi3Var, byte b) {
        this.a = b;
        this.b = oi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oi3 oi3Var = this.b;
        switch (b) {
            case 0:
                oi3Var.p(true, false);
                return;
            case 1:
                gk5 gk5Var = oi3Var.K;
                if (gk5Var != null) {
                    gk5Var.f(true);
                }
                oi3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                oi3Var.c();
                return;
        }
    }
}
