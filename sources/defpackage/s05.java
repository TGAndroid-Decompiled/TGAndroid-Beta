package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class s05 extends ve3 {
    public final ColorDrawable F;
    public final b15 G;

    public s05(b15 b15Var) {
        this.G = b15Var;
        this.F = new ColorDrawable(b15Var.z1);
    }

    @Override
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override
    public final boolean r(hh9 hh9Var, r99 r99Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(hh9Var);
            return false;
        }
        View view = hh9Var.a;
        if (view instanceof y05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(hh9Var, r99Var, i, i2, i3, i4);
    }

    @Override
    public final void x(hh9 hh9Var) {
        hh9Var.a.setTranslationZ(0.0f);
        hh9Var.a.setBackground(null);
    }
}
