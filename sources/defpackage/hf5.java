package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class hf5 implements Runnable {
    public final byte a;
    public final sf5 b;

    public hf5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.finishFragment();
                return;
            case 1:
                sf5Var.j0();
                sf5Var.f0();
                return;
            case 2:
                sf5Var.getClass();
                sf5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                sf5Var.n.postOnAnimation(new hf5(sf5Var, (byte) 1));
                return;
        }
    }
}
