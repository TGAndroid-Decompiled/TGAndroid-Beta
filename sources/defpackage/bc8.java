package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class bc8 implements yz7, vd {
    public final byte a;
    public final ad8 b;

    public bc8(ad8 ad8Var, byte b) {
        this.a = b;
        this.b = ad8Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
            case 1:
                ad8Var.finishFragment();
                return;
            default:
                ad8Var.C0();
                return;
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        ad8 ad8Var = this.b;
        ad8Var.c0 = I0;
        jc8 jc8Var = ad8Var.h.b;
        int i = I0.a;
        int paddingTop = jc8Var.getPaddingTop();
        xw5 xw5Var = ad8Var.c0;
        jc8Var.setPadding(i, paddingTop, xw5Var.c, bm.M(72.0f) + xw5Var.d);
        jc8 jc8Var2 = ad8Var.n.b;
        int i2 = ad8Var.c0.a;
        int paddingTop2 = jc8Var2.getPaddingTop();
        xw5 xw5Var2 = ad8Var.c0;
        jc8Var2.setPadding(i2, paddingTop2, xw5Var2.c, bm.M(72.0f) + xw5Var2.d);
        FrameLayout frameLayout = ad8Var.Q;
        xw5 xw5Var3 = ad8Var.c0;
        frameLayout.setPadding(xw5Var3.a, 0, xw5Var3.c, xw5Var3.d);
        return rdd.b;
    }
}
