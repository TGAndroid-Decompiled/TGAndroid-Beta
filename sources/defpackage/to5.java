package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class to5 implements Runnable {
    public final byte a;
    public final ep5 b;

    public to5(ep5 ep5Var, byte b) {
        this.a = b;
        this.b = ep5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep5 ep5Var = this.b;
        switch (b) {
            case 0:
                ep5Var.finishFragment();
                return;
            case 1:
                ep5Var.r0();
                ep5Var.n0();
                return;
            case 2:
                ep5Var.getClass();
                ep5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ep5Var.n.postOnAnimation(new to5(ep5Var, (byte) 1));
                return;
        }
    }
}
