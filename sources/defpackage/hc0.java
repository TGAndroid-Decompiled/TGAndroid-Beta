package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class hc0 implements Runnable {
    public final byte a;
    public final xc0 b;

    public hc0(xc0 xc0Var, byte b) {
        this.a = b;
        this.b = xc0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc0 xc0Var = this.b;
        switch (b) {
            case 0:
                if (!xc0Var.T) {
                    if (xc0Var.N > 0.0f) {
                        if (xc0Var.M != null) {
                            xc0Var.F = 1.0f;
                            xc0Var.G = true;
                        }
                        bm.w1(xc0Var.fragmentView);
                        return;
                    }
                    xc0Var.o0(!xc0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                xc0Var.getClass();
                xc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
