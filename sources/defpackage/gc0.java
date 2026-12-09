package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class gc0 implements Runnable {
    public final byte a;
    public final wc0 b;

    public gc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                if (!wc0Var.V) {
                    if (wc0Var.O > 0.0f) {
                        if (wc0Var.N != null) {
                            wc0Var.F = 1.0f;
                            wc0Var.G = true;
                        }
                        bm.w1(wc0Var.fragmentView);
                        return;
                    }
                    wc0Var.l0(!wc0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                wc0Var.getClass();
                wc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
