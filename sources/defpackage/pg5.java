package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class pg5 implements Runnable {
    public final byte a;
    public final ah5 b;

    public pg5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.finishFragment();
                return;
            case 1:
                ah5Var.k0();
                ah5Var.g0();
                return;
            case 2:
                ah5Var.getClass();
                ah5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ah5Var.n.postOnAnimation(new pg5(ah5Var, (byte) 1));
                return;
        }
    }
}
