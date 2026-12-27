package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class ak8 implements s78, ve {
    public final byte a;
    public final yk8 b;

    public ak8(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        yk8 yk8Var = this.b;
        yk8Var.f0 = J0;
        ik8 ik8Var = yk8Var.h.b;
        int i = J0.a;
        int paddingTop = ik8Var.getPaddingTop();
        t26 t26Var = yk8Var.f0;
        ik8Var.setPadding(i, paddingTop, t26Var.c, an.M(72.0f) + t26Var.d);
        ik8 ik8Var2 = yk8Var.n.b;
        int i2 = yk8Var.f0.a;
        int paddingTop2 = ik8Var2.getPaddingTop();
        t26 t26Var2 = yk8Var.f0;
        ik8Var2.setPadding(i2, paddingTop2, t26Var2.c, an.M(72.0f) + t26Var2.d);
        FrameLayout frameLayout = yk8Var.T;
        t26 t26Var3 = yk8Var.f0;
        frameLayout.setPadding(t26Var3.a, 0, t26Var3.c, t26Var3.d);
        return w9f.b;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        yk8 yk8Var = this.b;
        switch (b) {
            case 1:
                yk8Var.finishFragment();
                return;
            default:
                yk8Var.J0();
                return;
        }
    }
}
