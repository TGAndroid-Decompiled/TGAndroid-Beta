package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
public final class pe2 implements Runnable {
    public final byte a;
    public final bf2 b;

    public pe2(bf2 bf2Var, byte b) {
        this.a = b;
        this.b = bf2Var;
    }

    @Override
    public final void run() {
        boolean A2;
        switch (this.a) {
            case 0:
                ve2 ve2Var = this.b.rb;
                if (ve2Var != null) {
                    ve2Var.r();
                    return;
                }
                return;
            default:
                bf2 bf2Var = this.b;
                pe2 pe2Var = bf2Var.Vb;
                ug7 ug7Var = bf2Var.W5;
                if (ug7Var != null && (A2 = bf2Var.A2(ug7Var)) != bf2Var.n3) {
                    bf2Var.n3 = A2;
                    if (!A2) {
                        cm.g3(pe2Var, 1000L);
                        bf2Var.Eb = true;
                        int M = bf2Var.j7 - cm.M(91.0f);
                        bf2Var.k3 = new StaticLayout(TextUtils.ellipsize(on6.M0(2131753951, null), j6c.B2, M, TextUtils.TruncateAt.END), j6c.B2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        ug7 ug7Var2 = bf2Var.W5;
                        bf2Var.W5 = null;
                        bf2Var.D3(ug7Var2, bf2Var.N, bf2Var.I, bf2Var.H, bf2Var.J, false);
                    }
                }
                if (bf2Var.n3) {
                    bf2Var.invalidate();
                    bf2Var.Eb = false;
                    return;
                }
                RectF rectF = bf2Var.i4;
                bf2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                if (bf2Var.Eb) {
                    cm.g3(pe2Var, 1000L);
                    return;
                }
                return;
        }
    }
}
