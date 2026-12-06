package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class ed2 implements Runnable {
    public final byte a;
    public final qd2 b;

    public ed2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override
    public final void run() {
        boolean x2;
        switch (this.a) {
            case 0:
                kd2 kd2Var = this.b.hb;
                if (kd2Var != null) {
                    kd2Var.q();
                    return;
                }
                return;
            default:
                qd2 qd2Var = this.b;
                ed2 ed2Var = qd2Var.Lb;
                k97 k97Var = qd2Var.S5;
                if (k97Var != null && (x2 = qd2Var.x2(k97Var)) != qd2Var.j3) {
                    qd2Var.j3 = x2;
                    if (!x2) {
                        ul.f3(ed2Var, 1000L);
                        qd2Var.ub = true;
                        int M = qd2Var.d7 - ul.M(91.0f);
                        qd2Var.g3 = new StaticLayout(TextUtils.ellipsize(fg6.M0(2131753951, null), svb.H2, M, TextUtils.TruncateAt.END), svb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        k97 k97Var2 = qd2Var.S5;
                        qd2Var.S5 = null;
                        qd2Var.w3(k97Var2, qd2Var.K, qd2Var.F, qd2Var.E, qd2Var.G, false);
                    }
                }
                if (qd2Var.j3) {
                    qd2Var.invalidate();
                    qd2Var.ub = false;
                    return;
                }
                RectF rectF = qd2Var.e4;
                qd2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (qd2Var.ub) {
                    ul.f3(ed2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
