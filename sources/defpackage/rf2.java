package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class rf2 implements Runnable {
    public final byte a;
    public final eg2 b;

    public rf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final void run() {
        boolean H2;
        switch (this.a) {
            case 0:
                xf2 xf2Var = this.b.rb;
                if (xf2Var != null) {
                    xf2Var.q();
                    return;
                }
                return;
            default:
                eg2 eg2Var = this.b;
                rf2 rf2Var = eg2Var.Vb;
                fi7 fi7Var = eg2Var.W5;
                if (fi7Var != null && (H2 = eg2Var.H2(fi7Var)) != eg2Var.n3) {
                    eg2Var.n3 = H2;
                    if (!H2) {
                        cn.h3(rf2Var, 1000L);
                        eg2Var.Eb = true;
                        int M = eg2Var.j7 - cn.M(91.0f);
                        eg2Var.k3 = new StaticLayout(TextUtils.ellipsize(xo6.M0(2131753919, null), l8c.B2, M, TextUtils.TruncateAt.END), l8c.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        fi7 fi7Var2 = eg2Var.W5;
                        eg2Var.W5 = null;
                        eg2Var.L3(fi7Var2, eg2Var.N, eg2Var.I, eg2Var.H, eg2Var.J);
                    }
                }
                if (eg2Var.n3) {
                    eg2Var.invalidate();
                    eg2Var.Eb = false;
                    return;
                }
                RectF rectF = eg2Var.i4;
                eg2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (eg2Var.Eb) {
                    cn.h3(rf2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
