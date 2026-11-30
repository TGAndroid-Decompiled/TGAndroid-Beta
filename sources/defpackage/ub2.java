package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class ub2 implements Runnable {
    public final byte a;
    public final fc2 b;

    public ub2(fc2 fc2Var, byte b) {
        this.a = b;
        this.b = fc2Var;
    }

    @Override
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                zb2 zb2Var = this.b.fb;
                if (zb2Var != null) {
                    zb2Var.q();
                    return;
                }
                return;
            default:
                fc2 fc2Var = this.b;
                ub2 ub2Var = fc2Var.Jb;
                a77 a77Var = fc2Var.Q5;
                if (a77Var != null && (z2 = fc2Var.z2(a77Var)) != fc2Var.h3) {
                    fc2Var.h3 = z2;
                    if (!z2) {
                        hl.e3(ub2Var, 1000L);
                        fc2Var.sb = true;
                        int M = fc2Var.b7 - hl.M(91.0f);
                        fc2Var.e3 = new StaticLayout(TextUtils.ellipsize(xd6.M0(2131753951, null), xrb.H2, M, TextUtils.TruncateAt.END), xrb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        a77 a77Var2 = fc2Var.Q5;
                        fc2Var.Q5 = null;
                        fc2Var.z3(a77Var2, fc2Var.L, fc2Var.G, fc2Var.F, fc2Var.H, false);
                    }
                }
                if (fc2Var.h3) {
                    fc2Var.invalidate();
                    fc2Var.sb = false;
                    return;
                }
                RectF rectF = fc2Var.c4;
                fc2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (fc2Var.sb) {
                    hl.e3(ub2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
