package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class lx0 implements Runnable {
    public final byte a;
    public final yx0 b;

    public lx0(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                px0 px0Var = yx0Var.c;
                gl.C2(px0Var);
                yx0Var.f1.getLayoutContainer().addView(px0Var);
                return;
            case 1:
                yx0Var.dismiss();
                return;
            case 2:
                try {
                    yx0Var.F();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 3:
                yx0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                yx0Var.dismiss();
                or7.f(dgc.t0).k(191, new Object[0]);
                gl.e3(new wj6((byte) 18), 220L);
                return;
            default:
                yx0Var.b0 = true;
                yx0Var.c0 = true;
                return;
        }
    }
}
