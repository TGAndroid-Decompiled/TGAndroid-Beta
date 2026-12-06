package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ii3 implements Runnable {
    public final byte a;
    public final ti3 b;

    public ii3(ti3 ti3Var, byte b) {
        this.a = b;
        this.b = ti3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ti3 ti3Var = this.b;
        switch (b) {
            case 0:
                ti3Var.p(true, false);
                return;
            case 1:
                uk5 uk5Var = ti3Var.K;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                ti3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                ti3Var.c();
                return;
        }
    }
}
