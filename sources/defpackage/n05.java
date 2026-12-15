package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class n05 extends ve3 {
    public final ColorDrawable F;
    public final w05 G;

    public n05(w05 w05Var) {
        this.G = w05Var;
        this.F = new ColorDrawable(w05Var.z1);
    }

    @Override
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override
    public final boolean r(bh9 bh9Var, l99 l99Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(bh9Var);
            return false;
        }
        View view = bh9Var.a;
        if (view instanceof t05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(bh9Var, l99Var, i, i2, i3, i4);
    }

    @Override
    public final void x(bh9 bh9Var) {
        bh9Var.a.setTranslationZ(0.0f);
        bh9Var.a.setBackground(null);
    }
}
