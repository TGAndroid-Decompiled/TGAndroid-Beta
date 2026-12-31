package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class fz4 extends ad3 {
    public final ColorDrawable F;

    public fz4(nz4 nz4Var) {
        this.F = new ColorDrawable(nz4Var.z1);
    }

    @Override
    public final boolean r(rc9 rc9Var, n59 n59Var, int i, int i2, int i3, int i4) {
        View view = rc9Var.a;
        if (view instanceof lz4) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / pm.M(44.0f));
        }
        return super.r(rc9Var, n59Var, i, i2, i3, i4);
    }

    @Override
    public final void x(rc9 rc9Var) {
        rc9Var.a.setTranslationZ(0.0f);
        rc9Var.a.setBackground(null);
    }
}
