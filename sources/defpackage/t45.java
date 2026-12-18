package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class t45 extends pg3 {
    public final ColorDrawable F;
    public final c55 G;

    public t45(c55 c55Var) {
        this.G = c55Var;
        this.F = new ColorDrawable(c55Var.C1);
    }

    @Override
    public final void m() {
        this.G.p1 = false;
        super.m();
    }

    @Override
    public final boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4) {
        if (this.G.p1) {
            v(co9Var);
            return false;
        }
        View view = co9Var.a;
        if (view instanceof z45) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / cm.M(44.0f));
        }
        return super.r(co9Var, mg9Var, i, i2, i3, i4);
    }

    @Override
    public final void x(co9 co9Var) {
        co9Var.a.setTranslationZ(0.0f);
        co9Var.a.setBackground(null);
    }
}
