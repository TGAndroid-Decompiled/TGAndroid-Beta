package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class gf5 implements Runnable {
    public final byte a;
    public final rf5 b;

    public gf5(rf5 rf5Var, byte b) {
        this.a = b;
        this.b = rf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rf5 rf5Var = this.b;
        switch (b) {
            case 0:
                rf5Var.finishFragment();
                return;
            case 1:
                rf5Var.k0();
                rf5Var.g0();
                return;
            case 2:
                rf5Var.getClass();
                rf5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                rf5Var.n.postOnAnimation(new gf5(rf5Var, (byte) 1));
                return;
        }
    }
}
