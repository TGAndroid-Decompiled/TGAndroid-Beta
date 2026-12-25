package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class dj8 implements a78, we {
    public final byte a;
    public final ck8 b;

    public dj8(ck8 ck8Var, byte b) {
        this.a = b;
        this.b = ck8Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ck8 ck8Var = this.b;
        switch (b) {
            case 1:
                ck8Var.finishFragment();
                return;
            default:
                ck8Var.J0();
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        ck8 ck8Var = this.b;
        ck8Var.f0 = J0;
        lj8 lj8Var = ck8Var.h.b;
        int i = J0.a;
        int paddingTop = lj8Var.getPaddingTop();
        x26 x26Var = ck8Var.f0;
        lj8Var.setPadding(i, paddingTop, x26Var.c, cn.M(72.0f) + x26Var.d);
        lj8 lj8Var2 = ck8Var.n.b;
        int i2 = ck8Var.f0.a;
        int paddingTop2 = lj8Var2.getPaddingTop();
        x26 x26Var2 = ck8Var.f0;
        lj8Var2.setPadding(i2, paddingTop2, x26Var2.c, cn.M(72.0f) + x26Var2.d);
        FrameLayout frameLayout = ck8Var.T;
        x26 x26Var3 = ck8Var.f0;
        frameLayout.setPadding(x26Var3.a, 0, x26Var3.c, x26Var3.d);
        return ipd.b;
    }
}
