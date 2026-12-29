package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class bj5 implements Runnable {
    public final byte a;
    public final lj5 b;

    public bj5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                lj5Var.finishFragment();
                return;
            case 1:
                lj5Var.s0();
                lj5Var.o0();
                return;
            case 2:
                lj5Var.getClass();
                lj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                lj5Var.n.postOnAnimation(new bj5(lj5Var, (byte) 1));
                return;
        }
    }
}
