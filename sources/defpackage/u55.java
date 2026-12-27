package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class u55 extends lh3 {
    public final ColorDrawable F;

    public u55(d65 d65Var) {
        this.F = new ColorDrawable(d65Var.z1);
    }

    @Override
    public final boolean r(pp9 pp9Var, ai9 ai9Var, int i, int i2, int i3, int i4) {
        View view = pp9Var.a;
        if (view instanceof a65) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / an.M(44.0f));
        }
        return super.r(pp9Var, ai9Var, i, i2, i3, i4);
    }

    @Override
    public final void x(pp9 pp9Var) {
        pp9Var.a.setTranslationZ(0.0f);
        pp9Var.a.setBackground(null);
    }
}
