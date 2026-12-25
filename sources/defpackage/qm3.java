package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class qm3 implements Runnable {
    public final byte a;
    public final cn3 b;

    public qm3(cn3 cn3Var, byte b) {
        this.a = b;
        this.b = cn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cn3 cn3Var = this.b;
        switch (b) {
            case 0:
                cn3Var.p(true, false);
                return;
            case 1:
                ss5 ss5Var = cn3Var.N;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                cn3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                cn3Var.c();
                return;
        }
    }
}
