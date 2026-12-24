package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class a65 extends th3 {
    public final ColorDrawable F;
    public final j65 G;

    public a65(j65 j65Var) {
        this.G = j65Var;
        this.F = new ColorDrawable(j65Var.C1);
    }

    @Override
    public final void m() {
        this.G.p1 = false;
        super.m();
    }

    @Override
    public final boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4) {
        if (this.G.p1) {
            v(vp9Var);
            return false;
        }
        View view = vp9Var.a;
        if (view instanceof g65) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / cn.M(44.0f));
        }
        return super.r(vp9Var, gi9Var, i, i2, i3, i4);
    }

    @Override
    public final void x(vp9 vp9Var) {
        vp9Var.a.setTranslationZ(0.0f);
        vp9Var.a.setBackground(null);
    }
}
