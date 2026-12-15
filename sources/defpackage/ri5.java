package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ri5 implements Runnable {
    public final byte a;
    public final cj5 b;

    public ri5(cj5 cj5Var, byte b) {
        this.a = b;
        this.b = cj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cj5 cj5Var = this.b;
        switch (b) {
            case 0:
                cj5Var.finishFragment();
                return;
            case 1:
                cj5Var.l0();
                cj5Var.h0();
                return;
            case 2:
                cj5Var.getClass();
                cj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                cj5Var.n.postOnAnimation(new ri5(cj5Var, (byte) 1));
                return;
        }
    }
}
