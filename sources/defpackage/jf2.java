package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class jf2 implements Runnable {
    public final byte a;
    public final wf2 b;

    public jf2(wf2 wf2Var, byte b) {
        this.a = b;
        this.b = wf2Var;
    }

    @Override
    public final void run() {
        boolean I2;
        switch (this.a) {
            case 0:
                pf2 pf2Var = this.b.rb;
                if (pf2Var != null) {
                    pf2Var.r();
                    return;
                }
                return;
            default:
                wf2 wf2Var = this.b;
                jf2 jf2Var = wf2Var.Vb;
                vh7 vh7Var = wf2Var.W5;
                if (vh7Var != null && (I2 = wf2Var.I2(vh7Var)) != wf2Var.n3) {
                    wf2Var.n3 = I2;
                    if (!I2) {
                        an.i3(jf2Var, 1000L);
                        wf2Var.Eb = true;
                        int M = wf2Var.j7 - an.M(91.0f);
                        wf2Var.k3 = new StaticLayout(TextUtils.ellipsize(qo6.M0(2131753919, null), ord.B2, M, TextUtils.TruncateAt.END), ord.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        vh7 vh7Var2 = wf2Var.W5;
                        wf2Var.W5 = null;
                        wf2Var.M3(vh7Var2, wf2Var.N, wf2Var.I, wf2Var.H, wf2Var.J);
                    }
                }
                if (wf2Var.n3) {
                    wf2Var.invalidate();
                    wf2Var.Eb = false;
                    return;
                }
                RectF rectF = wf2Var.i4;
                wf2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (wf2Var.Eb) {
                    an.i3(jf2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
