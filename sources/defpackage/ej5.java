package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ej5 implements Runnable {
    public final byte a;
    public final pj5 b;

    public ej5(pj5 pj5Var, byte b) {
        this.a = b;
        this.b = pj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pj5 pj5Var = this.b;
        switch (b) {
            case 0:
                pj5Var.finishFragment();
                return;
            case 1:
                pj5Var.k0();
                pj5Var.g0();
                return;
            case 2:
                pj5Var.getClass();
                pj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                pj5Var.n.postOnAnimation(new ej5(pj5Var, (byte) 1));
                return;
        }
    }
}
