package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class uz0 implements Runnable {
    public final byte a;
    public final h01 b;

    public uz0(h01 h01Var, byte b) {
        this.a = b;
        this.b = h01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                yz0 yz0Var = h01Var.c;
                cn.F2(yz0Var);
                h01Var.i1.getLayoutContainer().addView(yz0Var);
                return;
            case 1:
                h01Var.dismiss();
                return;
            case 2:
                try {
                    h01Var.D();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 3:
                h01Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                h01Var.dismiss();
                v28.f(yuc.w0).k(193, new Object[0]);
                cn.h3(new sy6((byte) 17), 220L);
                return;
            default:
                h01Var.e0 = true;
                h01Var.f0 = true;
                return;
        }
    }
}
