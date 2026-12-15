package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ti5 implements Runnable {
    public final byte a;
    public final ej5 b;

    public ti5(ej5 ej5Var, byte b) {
        this.a = b;
        this.b = ej5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ej5 ej5Var = this.b;
        switch (b) {
            case 0:
                ej5Var.finishFragment();
                return;
            case 1:
                ej5Var.l0();
                ej5Var.h0();
                return;
            case 2:
                ej5Var.getClass();
                ej5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ej5Var.n.postOnAnimation(new ti5(ej5Var, (byte) 1));
                return;
        }
    }
}
