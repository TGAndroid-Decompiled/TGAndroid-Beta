package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class cg5 implements Runnable {
    public final byte a;
    public final ng5 b;

    public cg5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 0:
                ng5Var.finishFragment();
                return;
            case 1:
                ng5Var.k0();
                ng5Var.g0();
                return;
            case 2:
                ng5Var.getClass();
                ng5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ng5Var.n.postOnAnimation(new cg5(ng5Var, (byte) 1));
                return;
        }
    }
}
