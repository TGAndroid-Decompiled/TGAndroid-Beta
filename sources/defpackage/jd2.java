package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class jd2 implements Runnable {
    public final byte a;
    public final vd2 b;

    public jd2(vd2 vd2Var, byte b) {
        this.a = b;
        this.b = vd2Var;
    }

    @Override
    public final void run() {
        boolean x2;
        switch (this.a) {
            case 0:
                pd2 pd2Var = this.b.hb;
                if (pd2Var != null) {
                    pd2Var.q();
                    return;
                }
                return;
            default:
                vd2 vd2Var = this.b;
                jd2 jd2Var = vd2Var.Lb;
                pa7 pa7Var = vd2Var.S5;
                if (pa7Var != null && (x2 = vd2Var.x2(pa7Var)) != vd2Var.j3) {
                    vd2Var.j3 = x2;
                    if (!x2) {
                        bm.g3(jd2Var, 1000L);
                        vd2Var.ub = true;
                        int M = vd2Var.d7 - bm.M(91.0f);
                        vd2Var.g3 = new StaticLayout(TextUtils.ellipsize(kh6.M0(2131753951, null), nwb.H2, M, TextUtils.TruncateAt.END), nwb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        pa7 pa7Var2 = vd2Var.S5;
                        vd2Var.S5 = null;
                        vd2Var.w3(pa7Var2, vd2Var.K, vd2Var.F, vd2Var.E, vd2Var.G, false);
                    }
                }
                if (vd2Var.j3) {
                    vd2Var.invalidate();
                    vd2Var.ub = false;
                    return;
                }
                RectF rectF = vd2Var.e4;
                vd2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (vd2Var.ub) {
                    bm.g3(jd2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
