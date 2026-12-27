package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class qz0 implements Runnable {
    public final byte a;
    public final d01 b;

    public qz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                uz0 uz0Var = d01Var.c;
                an.F2(uz0Var);
                d01Var.i1.getLayoutContainer().addView(uz0Var);
                return;
            case 1:
                d01Var.dismiss();
                return;
            case 2:
                try {
                    d01Var.C();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 3:
                d01Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                d01Var.dismiss();
                e38.f(mfe.w0).k(193, new Object[0]);
                an.i3(new w07((byte) 16), 220L);
                return;
            default:
                d01Var.e0 = true;
                d01Var.f0 = true;
                return;
        }
    }
}
