package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class qc2 implements Runnable {
    public final byte a;
    public final bd2 b;

    public qc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                vc2 vc2Var = this.b.fb;
                if (vc2Var != null) {
                    vc2Var.q();
                    return;
                }
                return;
            default:
                bd2 bd2Var = this.b;
                qc2 qc2Var = bd2Var.Jb;
                s67 s67Var = bd2Var.Q5;
                if (s67Var != null && (z2 = bd2Var.z2(s67Var)) != bd2Var.h3) {
                    bd2Var.h3 = z2;
                    if (!z2) {
                        hm.d3(qc2Var, 1000L);
                        bd2Var.sb = true;
                        int L = bd2Var.b7 - hm.L(91.0f);
                        bd2Var.e3 = new StaticLayout(TextUtils.ellipsize(nd6.M0(2131753927, null), brb.H2, L, TextUtils.TruncateAt.END), brb.H2, L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        s67 s67Var2 = bd2Var.Q5;
                        bd2Var.Q5 = null;
                        bd2Var.z3(s67Var2, bd2Var.L, bd2Var.G, bd2Var.F, bd2Var.H, false);
                    }
                }
                if (bd2Var.h3) {
                    bd2Var.invalidate();
                    bd2Var.sb = false;
                    return;
                }
                RectF rectF = bd2Var.c4;
                bd2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (bd2Var.sb) {
                    hm.d3(qc2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
