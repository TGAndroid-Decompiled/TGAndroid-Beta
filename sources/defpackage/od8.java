package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class od8 implements t18, re {
    public final byte a;
    public final ne8 b;

    public od8(ne8 ne8Var, byte b) {
        this.a = b;
        this.b = ne8Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ne8 ne8Var = this.b;
        switch (b) {
            case 1:
                ne8Var.finishFragment();
                return;
            default:
                ne8Var.J0();
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        ne8 ne8Var = this.b;
        ne8Var.f0 = J0;
        wd8 wd8Var = ne8Var.h.b;
        int i = J0.a;
        int paddingTop = wd8Var.getPaddingTop();
        ex5 ex5Var = ne8Var.f0;
        wd8Var.setPadding(i, paddingTop, ex5Var.c, nm.M(72.0f) + ex5Var.d);
        wd8 wd8Var2 = ne8Var.n.b;
        int i2 = ne8Var.f0.a;
        int paddingTop2 = wd8Var2.getPaddingTop();
        ex5 ex5Var2 = ne8Var.f0;
        wd8Var2.setPadding(i2, paddingTop2, ex5Var2.c, nm.M(72.0f) + ex5Var2.d);
        FrameLayout frameLayout = ne8Var.T;
        ex5 ex5Var3 = ne8Var.f0;
        frameLayout.setPadding(ex5Var3.a, 0, ex5Var3.c, ex5Var3.d);
        return b4g.b;
    }
}
