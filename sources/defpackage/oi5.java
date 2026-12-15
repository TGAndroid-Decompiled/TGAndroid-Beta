package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class oi5 implements Runnable {
    public final byte a;
    public final zi5 b;

    public oi5(zi5 zi5Var, byte b) {
        this.a = b;
        this.b = zi5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zi5 zi5Var = this.b;
        switch (b) {
            case 0:
                zi5Var.finishFragment();
                return;
            case 1:
                zi5Var.l0();
                zi5Var.h0();
                return;
            case 2:
                zi5Var.getClass();
                zi5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                zi5Var.n.postOnAnimation(new oi5(zi5Var, (byte) 1));
                return;
        }
    }
}
