package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class jg5 implements Runnable {
    public final byte a;
    public final ug5 b;

    public jg5(ug5 ug5Var, byte b) {
        this.a = b;
        this.b = ug5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 0:
                ug5Var.finishFragment();
                return;
            case 1:
                ug5Var.k0();
                ug5Var.g0();
                return;
            case 2:
                ug5Var.getClass();
                ug5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ug5Var.n.postOnAnimation(new jg5(ug5Var, (byte) 1));
                return;
        }
    }
}
