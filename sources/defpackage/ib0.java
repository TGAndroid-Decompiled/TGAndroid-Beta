package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ib0 implements Runnable {
    public final byte a;
    public final yb0 b;

    public ib0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                if (!yb0Var.V) {
                    if (yb0Var.O > 0.0f) {
                        if (yb0Var.N != null) {
                            yb0Var.F = 1.0f;
                            yb0Var.G = true;
                        }
                        gl.u1(yb0Var.fragmentView);
                        return;
                    }
                    yb0Var.l0(!yb0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                yb0Var.getClass();
                yb0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
