package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class oj3 implements Runnable {
    public final byte a;
    public final ak3 b;

    public oj3(ak3 ak3Var, byte b) {
        this.a = b;
        this.b = ak3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ak3 ak3Var = this.b;
        switch (b) {
            case 0:
                ak3Var.p(true, false);
                return;
            case 1:
                an5 an5Var = ak3Var.N;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                ak3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                ak3Var.c();
                return;
        }
    }
}
