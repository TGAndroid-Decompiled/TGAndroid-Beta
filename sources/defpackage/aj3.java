package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class aj3 implements Runnable {
    public final byte a;
    public final lj3 b;

    public aj3(lj3 lj3Var, byte b) {
        this.a = b;
        this.b = lj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj3 lj3Var = this.b;
        switch (b) {
            case 0:
                lj3Var.p(true, false);
                return;
            case 1:
                xm5 xm5Var = lj3Var.K;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                lj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                lj3Var.c();
                return;
        }
    }
}
