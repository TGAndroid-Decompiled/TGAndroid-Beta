package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ko5 implements Runnable {
    public final byte a;
    public final vo5 b;

    public ko5(vo5 vo5Var, byte b) {
        this.a = b;
        this.b = vo5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo5 vo5Var = this.b;
        switch (b) {
            case 0:
                vo5Var.finishFragment();
                return;
            case 1:
                vo5Var.s0();
                vo5Var.o0();
                return;
            case 2:
                vo5Var.getClass();
                vo5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                vo5Var.n.postOnAnimation(new ko5(vo5Var, (byte) 1));
                return;
        }
    }
}
