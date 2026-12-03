package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class ad2 implements Runnable {
    public final byte a;
    public final md2 b;

    public ad2(md2 md2Var, byte b) {
        this.a = b;
        this.b = md2Var;
    }

    @Override
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                gd2 gd2Var = this.b.ib;
                if (gd2Var != null) {
                    gd2Var.r();
                    return;
                }
                return;
            default:
                md2 md2Var = this.b;
                ad2 ad2Var = md2Var.Mb;
                u87 u87Var = md2Var.T5;
                if (u87Var != null && (z2 = md2Var.z2(u87Var)) != md2Var.k3) {
                    md2Var.k3 = z2;
                    if (!z2) {
                        pl.f3(ad2Var, 1000L);
                        md2Var.vb = true;
                        int M = md2Var.e7 - pl.M(91.0f);
                        md2Var.h3 = new StaticLayout(TextUtils.ellipsize(qf6.M0(2131753951, null), wtb.H2, M, TextUtils.TruncateAt.END), wtb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        u87 u87Var2 = md2Var.T5;
                        md2Var.T5 = null;
                        md2Var.z3(u87Var2, md2Var.L, md2Var.G, md2Var.F, md2Var.H, false);
                    }
                }
                if (md2Var.k3) {
                    md2Var.invalidate();
                    md2Var.vb = false;
                    return;
                }
                RectF rectF = md2Var.f4;
                md2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (md2Var.vb) {
                    pl.f3(ad2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
