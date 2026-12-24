package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class fk8 implements x78, we {
    public final byte a;
    public final dl8 b;

    public fk8(dl8 dl8Var, byte b) {
        this.a = b;
        this.b = dl8Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        dl8 dl8Var = this.b;
        dl8Var.f0 = J0;
        nk8 nk8Var = dl8Var.h.b;
        int i = J0.a;
        int paddingTop = nk8Var.getPaddingTop();
        b36 b36Var = dl8Var.f0;
        nk8Var.setPadding(i, paddingTop, b36Var.c, cn.M(72.0f) + b36Var.d);
        nk8 nk8Var2 = dl8Var.n.b;
        int i2 = dl8Var.f0.a;
        int paddingTop2 = nk8Var2.getPaddingTop();
        b36 b36Var2 = dl8Var.f0;
        nk8Var2.setPadding(i2, paddingTop2, b36Var2.c, cn.M(72.0f) + b36Var2.d);
        FrameLayout frameLayout = dl8Var.T;
        b36 b36Var3 = dl8Var.f0;
        frameLayout.setPadding(b36Var3.a, 0, b36Var3.c, b36Var3.d);
        return rqd.b;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        dl8 dl8Var = this.b;
        switch (b) {
            case 1:
                dl8Var.finishFragment();
                return;
            default:
                dl8Var.J0();
                return;
        }
    }
}
