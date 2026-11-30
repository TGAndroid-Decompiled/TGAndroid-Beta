package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ed5 implements Runnable {
    public final byte a;
    public final pd5 b;

    public ed5(pd5 pd5Var, byte b) {
        this.a = b;
        this.b = pd5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd5 pd5Var = this.b;
        switch (b) {
            case 0:
                pd5Var.finishFragment();
                return;
            case 1:
                pd5Var.i0();
                pd5Var.e0();
                return;
            case 2:
                pd5Var.getClass();
                pd5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                pd5Var.n.postOnAnimation(new ed5(pd5Var, (byte) 1));
                return;
        }
    }
}
