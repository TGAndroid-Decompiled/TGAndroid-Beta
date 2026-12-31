package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class ub2 implements Runnable {
    public final byte a;
    public final hc2 b;

    public ub2(hc2 hc2Var, byte b) {
        this.a = b;
        this.b = hc2Var;
    }

    @Override
    public final void run() {
        boolean K2;
        switch (this.a) {
            case 0:
                ac2 ac2Var = this.b.Eb;
                if (ac2Var != null) {
                    ac2Var.s();
                    return;
                }
                return;
            default:
                hc2 hc2Var = this.b;
                ub2 ub2Var = hc2Var.jc;
                z77 z77Var = hc2Var.W5;
                if (z77Var != null && (K2 = hc2Var.K2(z77Var)) != hc2Var.n3) {
                    hc2Var.n3 = K2;
                    if (!K2) {
                        pm.i3(ub2Var, 1000L);
                        hc2Var.Sb = true;
                        int M = hc2Var.j7 - pm.M(91.0f);
                        hc2Var.k3 = new StaticLayout(TextUtils.ellipsize(rf6.M0(2131753919, null), ave.B2, M, TextUtils.TruncateAt.END), ave.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        z77 z77Var2 = hc2Var.W5;
                        hc2Var.W5 = null;
                        hc2Var.O3(z77Var2, hc2Var.N, hc2Var.I, hc2Var.H, hc2Var.J);
                    }
                }
                if (hc2Var.n3) {
                    hc2Var.invalidate();
                    hc2Var.Sb = false;
                    return;
                }
                RectF rectF = hc2Var.i4;
                hc2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (hc2Var.Sb) {
                    pm.i3(ub2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
