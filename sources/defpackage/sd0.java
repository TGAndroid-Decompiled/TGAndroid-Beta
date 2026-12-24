package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class sd0 implements Runnable {
    public final byte a;
    public final ie0 b;

    public sd0(ie0 ie0Var, byte b) {
        this.a = b;
        this.b = ie0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie0 ie0Var = this.b;
        switch (b) {
            case 0:
                if (!ie0Var.W) {
                    if (ie0Var.Q > 0.0f) {
                        if (ie0Var.P != null) {
                            ie0Var.I = 1.0f;
                            ie0Var.J = true;
                        }
                        cn.x1(ie0Var.fragmentView);
                        return;
                    }
                    ie0Var.u0(!ie0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                ie0Var.getClass();
                ie0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
