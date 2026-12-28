package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class nj3 implements Runnable {
    public final byte a;
    public final zj3 b;

    public nj3(zj3 zj3Var, byte b) {
        this.a = b;
        this.b = zj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zj3 zj3Var = this.b;
        switch (b) {
            case 0:
                zj3Var.p(true, false);
                return;
            case 1:
                ym5 ym5Var = zj3Var.N;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                zj3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                zj3Var.c();
                return;
        }
    }
}
