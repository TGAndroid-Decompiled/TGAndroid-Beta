package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class qf2 implements Runnable {
    public final byte a;
    public final dg2 b;

    public qf2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override
    public final void run() {
        boolean H2;
        switch (this.a) {
            case 0:
                wf2 wf2Var = this.b.rb;
                if (wf2Var != null) {
                    wf2Var.q();
                    return;
                }
                return;
            default:
                dg2 dg2Var = this.b;
                qf2 qf2Var = dg2Var.Vb;
                qh7 qh7Var = dg2Var.W5;
                if (qh7Var != null && (H2 = dg2Var.H2(qh7Var)) != dg2Var.n3) {
                    dg2Var.n3 = H2;
                    if (!H2) {
                        cn.h3(qf2Var, 1000L);
                        dg2Var.Eb = true;
                        int M = dg2Var.j7 - cn.M(91.0f);
                        dg2Var.k3 = new StaticLayout(TextUtils.ellipsize(uo6.M0(2131753919, null), d7c.B2, M, TextUtils.TruncateAt.END), d7c.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        qh7 qh7Var2 = dg2Var.W5;
                        dg2Var.W5 = null;
                        dg2Var.L3(qh7Var2, dg2Var.N, dg2Var.I, dg2Var.H, dg2Var.J);
                    }
                }
                if (dg2Var.n3) {
                    dg2Var.invalidate();
                    dg2Var.Eb = false;
                    return;
                }
                RectF rectF = dg2Var.i4;
                dg2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (dg2Var.Eb) {
                    cn.h3(qf2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
