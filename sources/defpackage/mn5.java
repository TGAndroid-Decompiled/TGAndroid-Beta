package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class mn5 implements Runnable {
    public final byte a;
    public final xn5 b;

    public mn5(xn5 xn5Var, byte b) {
        this.a = b;
        this.b = xn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xn5 xn5Var = this.b;
        switch (b) {
            case 0:
                xn5Var.finishFragment();
                return;
            case 1:
                xn5Var.r0();
                xn5Var.n0();
                return;
            case 2:
                xn5Var.getClass();
                xn5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                xn5Var.n.postOnAnimation(new mn5(xn5Var, (byte) 1));
                return;
        }
    }
}
