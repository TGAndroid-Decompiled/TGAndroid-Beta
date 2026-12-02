package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ci3 implements Runnable {
    public final byte a;
    public final ni3 b;

    public ci3(ni3 ni3Var, byte b) {
        this.a = b;
        this.b = ni3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni3 ni3Var = this.b;
        switch (b) {
            case 0:
                ni3Var.p(true, false);
                return;
            case 1:
                fk5 fk5Var = ni3Var.K;
                if (fk5Var != null) {
                    fk5Var.f(true);
                }
                ni3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                ni3Var.c();
                return;
        }
    }
}
