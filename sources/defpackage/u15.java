package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class u15 extends re3 {
    public final ColorDrawable F;

    public u15(c25 c25Var) {
        this.F = new ColorDrawable(c25Var.z1);
    }

    @Override
    public final boolean r(ci9 ci9Var, ua9 ua9Var, int i, int i2, int i3, int i4) {
        View view = ci9Var.a;
        if (view instanceof a25) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / nm.M(44.0f));
        }
        return super.r(ci9Var, ua9Var, i, i2, i3, i4);
    }

    @Override
    public final void x(ci9 ci9Var) {
        ci9Var.a.setTranslationZ(0.0f);
        ci9Var.a.setBackground(null);
    }
}
