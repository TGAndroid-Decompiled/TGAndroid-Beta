package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class cd2 implements Runnable {
    public final byte a;
    public final pd2 b;

    public cd2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override
    public final void run() {
        boolean K2;
        switch (this.a) {
            case 0:
                id2 id2Var = this.b.Eb;
                if (id2Var != null) {
                    id2Var.t();
                    return;
                }
                return;
            default:
                pd2 pd2Var = this.b;
                cd2 cd2Var = pd2Var.jc;
                dc7 dc7Var = pd2Var.W5;
                if (dc7Var != null && (K2 = pd2Var.K2(dc7Var)) != pd2Var.n3) {
                    pd2Var.n3 = K2;
                    if (!K2) {
                        nm.i3(cd2Var, 1000L);
                        pd2Var.Sb = true;
                        int M = pd2Var.j7 - nm.M(91.0f);
                        pd2Var.k3 = new StaticLayout(TextUtils.ellipsize(fj6.M0(2131753919, null), yle.B2, M, TextUtils.TruncateAt.END), yle.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        dc7 dc7Var2 = pd2Var.W5;
                        pd2Var.W5 = null;
                        pd2Var.O3(dc7Var2, pd2Var.N, pd2Var.I, pd2Var.H, pd2Var.J);
                    }
                }
                if (pd2Var.n3) {
                    pd2Var.invalidate();
                    pd2Var.Sb = false;
                    return;
                }
                RectF rectF = pd2Var.i4;
                pd2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (pd2Var.Sb) {
                    nm.i3(cd2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
