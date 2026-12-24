package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class sm3 implements Runnable {
    public final byte a;
    public final en3 b;

    public sm3(en3 en3Var, byte b) {
        this.a = b;
        this.b = en3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        en3 en3Var = this.b;
        switch (b) {
            case 0:
                en3Var.p(true, false);
                return;
            case 1:
                ws5 ws5Var = en3Var.N;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                en3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                en3Var.c();
                return;
        }
    }
}
