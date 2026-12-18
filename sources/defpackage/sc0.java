package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class sc0 implements Runnable {
    public final byte a;
    public final id0 b;

    public sc0(id0 id0Var, byte b) {
        this.a = b;
        this.b = id0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id0 id0Var = this.b;
        switch (b) {
            case 0:
                if (!id0Var.W) {
                    if (id0Var.Q > 0.0f) {
                        if (id0Var.P != null) {
                            id0Var.I = 1.0f;
                            id0Var.J = true;
                        }
                        cm.w1(id0Var.fragmentView);
                        return;
                    }
                    id0Var.u0(!id0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                id0Var.getClass();
                id0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
