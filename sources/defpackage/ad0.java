package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class ad0 implements Runnable {
    public final byte a;
    public final qd0 b;

    public ad0(qd0 qd0Var, byte b) {
        this.a = b;
        this.b = qd0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd0 qd0Var = this.b;
        switch (b) {
            case 0:
                if (!qd0Var.W) {
                    if (qd0Var.Q > 0.0f) {
                        if (qd0Var.P != null) {
                            qd0Var.I = 1.0f;
                            qd0Var.J = true;
                        }
                        nm.x1(qd0Var.fragmentView);
                        return;
                    }
                    qd0Var.v0(!qd0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                qd0Var.getClass();
                qd0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
