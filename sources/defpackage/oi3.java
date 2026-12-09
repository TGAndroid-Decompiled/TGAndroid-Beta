package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class oi3 implements Runnable {
    public final byte a;
    public final zi3 b;

    public oi3(zi3 zi3Var, byte b) {
        this.a = b;
        this.b = zi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zi3 zi3Var = this.b;
        switch (b) {
            case 0:
                zi3Var.p(true, false);
                return;
            case 1:
                yl5 yl5Var = zi3Var.K;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                zi3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                zi3Var.c();
                return;
        }
    }
}
