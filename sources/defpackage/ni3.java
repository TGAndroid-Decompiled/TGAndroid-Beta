package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ni3 implements Runnable {
    public final byte a;
    public final yi3 b;

    public ni3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                yi3Var.p(true, false);
                return;
            case 1:
                xl5 xl5Var = yi3Var.K;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                yi3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                yi3Var.c();
                return;
        }
    }
}
