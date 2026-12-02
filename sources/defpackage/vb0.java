package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class vb0 implements Runnable {
    public final byte a;
    public final lc0 b;

    public vb0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                if (!lc0Var.V) {
                    if (lc0Var.O > 0.0f) {
                        if (lc0Var.N != null) {
                            lc0Var.F = 1.0f;
                            lc0Var.G = true;
                        }
                        ol.u1(lc0Var.fragmentView);
                        return;
                    }
                    lc0Var.l0(!lc0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                lc0Var.getClass();
                lc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
