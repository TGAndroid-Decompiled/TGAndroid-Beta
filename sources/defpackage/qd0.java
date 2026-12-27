package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class qd0 implements Runnable {
    public final byte a;
    public final ge0 b;

    public qd0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 0:
                if (!ge0Var.W) {
                    if (ge0Var.Q > 0.0f) {
                        if (ge0Var.P != null) {
                            ge0Var.I = 1.0f;
                            ge0Var.J = true;
                        }
                        an.x1(ge0Var.fragmentView);
                        return;
                    }
                    ge0Var.v0(!ge0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                ge0Var.getClass();
                ge0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
