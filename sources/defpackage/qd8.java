package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class qd8 implements l18, vd {
    public final byte a;
    public final oe8 b;

    public qd8(oe8 oe8Var, byte b) {
        this.a = b;
        this.b = oe8Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        oe8 oe8Var = this.b;
        oe8Var.c0 = J0;
        yd8 yd8Var = oe8Var.h.b;
        int i = J0.a;
        int paddingTop = yd8Var.getPaddingTop();
        hx5 hx5Var = oe8Var.c0;
        yd8Var.setPadding(i, paddingTop, hx5Var.c, bm.M(72.0f) + hx5Var.d);
        yd8 yd8Var2 = oe8Var.n.b;
        int i2 = oe8Var.c0.a;
        int paddingTop2 = yd8Var2.getPaddingTop();
        hx5 hx5Var2 = oe8Var.c0;
        yd8Var2.setPadding(i2, paddingTop2, hx5Var2.c, bm.M(72.0f) + hx5Var2.d);
        FrameLayout frameLayout = oe8Var.Q;
        hx5 hx5Var3 = oe8Var.c0;
        frameLayout.setPadding(hx5Var3.a, 0, hx5Var3.c, hx5Var3.d);
        return bhd.b;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        oe8 oe8Var = this.b;
        switch (b) {
            case 1:
                oe8Var.finishFragment();
                return;
            default:
                oe8Var.C0();
                return;
        }
    }
}
