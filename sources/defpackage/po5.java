package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class po5 implements Runnable {
    public final byte a;
    public final ap5 b;

    public po5(ap5 ap5Var, byte b) {
        this.a = b;
        this.b = ap5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap5 ap5Var = this.b;
        switch (b) {
            case 0:
                ap5Var.finishFragment();
                return;
            case 1:
                ap5Var.r0();
                ap5Var.n0();
                return;
            case 2:
                ap5Var.getClass();
                ap5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ap5Var.n.postOnAnimation(new po5(ap5Var, (byte) 1));
                return;
        }
    }
}
