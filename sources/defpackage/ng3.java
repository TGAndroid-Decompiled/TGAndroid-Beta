package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ng3 implements Runnable {
    public final byte a;
    public final yg3 b;

    public ng3(yg3 yg3Var, byte b) {
        this.a = b;
        this.b = yg3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yg3 yg3Var = this.b;
        switch (b) {
            case 0:
                yg3Var.p(true, false);
                return;
            case 1:
                jh5 jh5Var = yg3Var.K;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                yg3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                yg3Var.c();
                return;
        }
    }
}
