package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class qi5 implements Runnable {
    public final byte a;
    public final bj5 b;

    public qi5(bj5 bj5Var, byte b) {
        this.a = b;
        this.b = bj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bj5 bj5Var = this.b;
        switch (b) {
            case 0:
                bj5Var.finishFragment();
                return;
            case 1:
                bj5Var.l0();
                bj5Var.h0();
                return;
            case 2:
                bj5Var.getClass();
                bj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                bj5Var.n.postOnAnimation(new qi5(bj5Var, (byte) 1));
                return;
        }
    }
}
