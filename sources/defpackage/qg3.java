package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class qg3 implements Runnable {
    public final byte a;
    public final bh3 b;

    public qg3(bh3 bh3Var, byte b) {
        this.a = b;
        this.b = bh3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bh3 bh3Var = this.b;
        switch (b) {
            case 0:
                bh3Var.p(true, false);
                return;
            case 1:
                ni5 ni5Var = bh3Var.K;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                bh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                bh3Var.c();
                return;
        }
    }
}
