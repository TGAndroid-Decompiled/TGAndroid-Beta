package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class dy0 implements Runnable {
    public final byte a;
    public final qy0 b;

    public dy0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                hy0 hy0Var = qy0Var.c;
                ul.D2(hy0Var);
                qy0Var.f1.getLayoutContainer().addView(hy0Var);
                return;
            case 1:
                qy0Var.dismiss();
                return;
            case 2:
                try {
                    qy0Var.E();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 3:
                qy0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                qy0Var.dismiss();
                yt7.f(uic.t0).k(193, new Object[0]);
                ul.f3(new hl6((byte) 18), 220L);
                return;
            default:
                qy0Var.b0 = true;
                qy0Var.c0 = true;
                return;
        }
    }
}
