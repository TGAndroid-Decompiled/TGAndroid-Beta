package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class fy0 implements Runnable {
    public final byte a;
    public final sy0 b;

    public fy0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                jy0 jy0Var = sy0Var.c;
                pm.F2(jy0Var);
                sy0Var.i1.getLayoutContainer().addView(jy0Var);
                return;
            case 1:
                sy0Var.dismiss();
                return;
            case 2:
                try {
                    sy0Var.C();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 3:
                sy0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                sy0Var.dismiss();
                ws7.f(zhf.w0).k(193, new Object[0]);
                pm.i3(new uj6((byte) 20), 220L);
                return;
            default:
                sy0Var.e0 = true;
                sy0Var.f0 = true;
                return;
        }
    }
}
