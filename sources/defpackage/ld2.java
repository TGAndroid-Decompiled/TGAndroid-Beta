package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class ld2 implements Runnable {
    public final byte a;
    public final yd2 b;

    public ld2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run() {
        boolean H2;
        switch (this.a) {
            case 0:
                rd2 rd2Var = this.b.kb;
                if (rd2Var != null) {
                    rd2Var.t();
                    return;
                }
                return;
            default:
                yd2 yd2Var = this.b;
                ld2 ld2Var = yd2Var.Ob;
                fc7 fc7Var = yd2Var.T5;
                if (fc7Var != null && (H2 = yd2Var.H2(fc7Var)) != yd2Var.k3) {
                    yd2Var.k3 = H2;
                    if (!H2) {
                        bm.h3(ld2Var, 1000L);
                        yd2Var.xb = true;
                        int M = yd2Var.g7 - bm.M(91.0f);
                        yd2Var.h3 = new StaticLayout(TextUtils.ellipsize(wi6.M0(2131753951, null), p0c.B2, M, TextUtils.TruncateAt.END), p0c.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        fc7 fc7Var2 = yd2Var.T5;
                        yd2Var.T5 = null;
                        yd2Var.K3(fc7Var2, yd2Var.K, yd2Var.F, yd2Var.E, yd2Var.G);
                    }
                }
                if (yd2Var.k3) {
                    yd2Var.invalidate();
                    yd2Var.xb = false;
                    return;
                }
                RectF rectF = yd2Var.f4;
                yd2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (yd2Var.xb) {
                    bm.h3(ld2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
