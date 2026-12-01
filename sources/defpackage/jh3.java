package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class jh3 implements Runnable {
    public final byte a;
    public final uh3 b;

    public jh3(uh3 uh3Var, byte b) {
        this.a = b;
        this.b = uh3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uh3 uh3Var = this.b;
        switch (b) {
            case 0:
                uh3Var.p(true, false);
                return;
            case 1:
                lj5 lj5Var = uh3Var.K;
                if (lj5Var != null) {
                    lj5Var.f(true);
                }
                uh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                uh3Var.c();
                return;
        }
    }
}
