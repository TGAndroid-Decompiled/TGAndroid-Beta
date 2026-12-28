package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class qy0 implements Runnable {
    public final byte a;
    public final dz0 b;

    public qy0(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                uy0 uy0Var = dz0Var.c;
                nm.F2(uy0Var);
                dz0Var.i1.getLayoutContainer().addView(uy0Var);
                return;
            case 1:
                dz0Var.dismiss();
                return;
            case 2:
                try {
                    dz0Var.C();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 3:
                dz0Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                dz0Var.dismiss();
                yv7.f(b6f.w0).k(193, new Object[0]);
                nm.i3(new yt6((byte) 16), 220L);
                return;
            default:
                dz0Var.e0 = true;
                dz0Var.f0 = true;
                return;
        }
    }
}
