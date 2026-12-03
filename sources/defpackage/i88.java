package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class i88 implements lw7, nd {
    public final byte a;
    public final h98 b;

    public i88(h98 h98Var, byte b) {
        this.a = b;
        this.b = h98Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        h98 h98Var = this.b;
        switch (b) {
            case 1:
                h98Var.finishFragment();
                return;
            default:
                h98Var.B0();
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        h98 h98Var = this.b;
        h98Var.c0 = I0;
        q88 q88Var = h98Var.h.b;
        int i = I0.a;
        int paddingTop = q88Var.getPaddingTop();
        gu5 gu5Var = h98Var.c0;
        q88Var.setPadding(i, paddingTop, gu5Var.c, pl.M(72.0f) + gu5Var.d);
        q88 q88Var2 = h98Var.n.b;
        int i2 = h98Var.c0.a;
        int paddingTop2 = q88Var2.getPaddingTop();
        gu5 gu5Var2 = h98Var.c0;
        q88Var2.setPadding(i2, paddingTop2, gu5Var2.c, pl.M(72.0f) + gu5Var2.d);
        FrameLayout frameLayout = h98Var.Q;
        gu5 gu5Var3 = h98Var.c0;
        frameLayout.setPadding(gu5Var3.a, 0, gu5Var3.c, gu5Var3.d);
        return d9d.b;
    }
}
