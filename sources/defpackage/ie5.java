package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ie5 implements Runnable {
    public final byte a;
    public final te5 b;

    public ie5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                te5Var.finishFragment();
                return;
            case 1:
                te5Var.j0();
                te5Var.f0();
                return;
            case 2:
                te5Var.getClass();
                te5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                te5Var.n.postOnAnimation(new ie5(te5Var, (byte) 1));
                return;
        }
    }
}
