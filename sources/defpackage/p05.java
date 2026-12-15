package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class p05 extends ve3 {
    public final ColorDrawable F;
    public final y05 G;

    public p05(y05 y05Var) {
        this.G = y05Var;
        this.F = new ColorDrawable(y05Var.z1);
    }

    @Override
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override
    public final boolean r(eh9 eh9Var, o99 o99Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(eh9Var);
            return false;
        }
        View view = eh9Var.a;
        if (view instanceof v05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(eh9Var, o99Var, i, i2, i3, i4);
    }

    @Override
    public final void x(eh9 eh9Var) {
        eh9Var.a.setTranslationZ(0.0f);
        eh9Var.a.setBackground(null);
    }
}
