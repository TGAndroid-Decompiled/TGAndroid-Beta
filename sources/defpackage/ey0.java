package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ey0 implements Runnable {
    public final byte a;
    public final ry0 b;

    public ey0(ry0 ry0Var, byte b) {
        this.a = b;
        this.b = ry0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                iy0 iy0Var = ry0Var.c;
                bm.F2(iy0Var);
                ry0Var.f1.getLayoutContainer().addView(iy0Var);
                return;
            case 1:
                ry0Var.dismiss();
                return;
            case 2:
                try {
                    ry0Var.E();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 3:
                ry0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                ry0Var.dismiss();
                xw7.f(znc.t0).k(193, new Object[0]);
                bm.h3(new ft6((byte) 17), 220L);
                return;
            default:
                ry0Var.b0 = true;
                ry0Var.c0 = true;
                return;
        }
    }
}
