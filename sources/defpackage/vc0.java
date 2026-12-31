package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class vc0 implements Runnable {
    public final byte a;
    public final ld0 b;

    public vc0(ld0 ld0Var, byte b) {
        this.a = b;
        this.b = ld0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ld0 ld0Var = this.b;
        switch (b) {
            case 0:
                if (!ld0Var.W) {
                    if (ld0Var.Q > 0.0f) {
                        if (ld0Var.P != null) {
                            ld0Var.I = 1.0f;
                            ld0Var.J = true;
                        }
                        pm.x1(ld0Var.fragmentView);
                        return;
                    }
                    ld0Var.u0(!ld0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                ld0Var.getClass();
                ld0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
