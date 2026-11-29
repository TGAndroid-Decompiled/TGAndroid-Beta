package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ae5 implements Runnable {
    public final byte a;
    public final le5 b;

    public ae5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.finishFragment();
                return;
            case 1:
                le5Var.k0();
                le5Var.g0();
                return;
            case 2:
                le5Var.getClass();
                le5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                le5Var.n.postOnAnimation(new ae5(le5Var, (byte) 1));
                return;
        }
    }
}
