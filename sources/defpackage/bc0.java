package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class bc0 implements Runnable {
    public final byte a;
    public final rc0 b;

    public bc0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                if (!rc0Var.V) {
                    if (rc0Var.O > 0.0f) {
                        if (rc0Var.N != null) {
                            rc0Var.F = 1.0f;
                            rc0Var.G = true;
                        }
                        ul.v1(rc0Var.fragmentView);
                        return;
                    }
                    rc0Var.l0(!rc0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                rc0Var.getClass();
                rc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
