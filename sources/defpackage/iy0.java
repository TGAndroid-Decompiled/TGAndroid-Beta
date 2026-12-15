package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class iy0 implements Runnable {
    public final byte a;
    public final vy0 b;

    public iy0(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                my0 my0Var = vy0Var.c;
                bm.E2(my0Var);
                vy0Var.f1.getLayoutContainer().addView(my0Var);
                return;
            case 1:
                vy0Var.dismiss();
                return;
            case 2:
                try {
                    vy0Var.F();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 3:
                vy0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                vy0Var.dismiss();
                rv7.f(dlc.t0).k(193, new Object[0]);
                bm.g3(new kn6((byte) 18), 220L);
                return;
            default:
                vy0Var.b0 = true;
                vy0Var.c0 = true;
                return;
        }
    }
}
