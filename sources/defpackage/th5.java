package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class th5 implements Runnable {
    public final byte a;
    public final ei5 b;

    public th5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 0:
                ei5Var.finishFragment();
                return;
            case 1:
                ei5Var.k0();
                ei5Var.g0();
                return;
            case 2:
                ei5Var.getClass();
                ei5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                ei5Var.n.postOnAnimation(new th5(ei5Var, (byte) 1));
                return;
        }
    }
}
