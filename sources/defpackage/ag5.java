package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ag5 implements Runnable {
    public final byte a;
    public final lg5 b;

    public ag5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                lg5Var.finishFragment();
                return;
            case 1:
                lg5Var.k0();
                lg5Var.g0();
                return;
            case 2:
                lg5Var.getClass();
                lg5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                lg5Var.n.postOnAnimation(new ag5(lg5Var, (byte) 1));
                return;
        }
    }
}
