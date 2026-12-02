package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class bg5 implements Runnable {
    public final byte a;
    public final mg5 b;

    public bg5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.finishFragment();
                return;
            case 1:
                mg5Var.k0();
                mg5Var.g0();
                return;
            case 2:
                mg5Var.getClass();
                mg5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                mg5Var.n.postOnAnimation(new bg5(mg5Var, (byte) 1));
                return;
        }
    }
}
