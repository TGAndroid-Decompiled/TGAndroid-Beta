package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class ub8 implements c08, re {
    public final byte a;
    public final uc8 b;

    public ub8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        uc8 uc8Var = this.b;
        uc8Var.f0 = J0;
        cc8 cc8Var = uc8Var.h.b;
        int i = J0.a;
        int paddingTop = cc8Var.getPaddingTop();
        dx5 dx5Var = uc8Var.f0;
        cc8Var.setPadding(i, paddingTop, dx5Var.c, nm.M(72.0f) + dx5Var.d);
        cc8 cc8Var2 = uc8Var.n.b;
        int i2 = uc8Var.f0.a;
        int paddingTop2 = cc8Var2.getPaddingTop();
        dx5 dx5Var2 = uc8Var.f0;
        cc8Var2.setPadding(i2, paddingTop2, dx5Var2.c, nm.M(72.0f) + dx5Var2.d);
        FrameLayout frameLayout = uc8Var.T;
        dx5 dx5Var3 = uc8Var.f0;
        frameLayout.setPadding(dx5Var3.a, 0, dx5Var3.c, dx5Var3.d);
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 1:
                uc8Var.finishFragment();
                return;
            default:
                uc8Var.J0();
                return;
        }
    }
}
