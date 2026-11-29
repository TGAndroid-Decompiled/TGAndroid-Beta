package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class nh3 implements Runnable {
    public final byte a;
    public final yh3 b;

    public nh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 0:
                yh3Var.p(true, false);
                return;
            case 1:
                ei5 ei5Var = yh3Var.K;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                yh3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                yh3Var.c();
                return;
        }
    }
}
