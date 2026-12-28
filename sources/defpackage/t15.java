package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class t15 extends qe3 {
    public final ColorDrawable F;

    public t15(b25 b25Var) {
        this.F = new ColorDrawable(b25Var.z1);
    }

    @Override
    public final boolean r(kg9 kg9Var, b99 b99Var, int i, int i2, int i3, int i4) {
        View view = kg9Var.a;
        if (view instanceof z15) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / nm.M(44.0f));
        }
        return super.r(kg9Var, b99Var, i, i2, i3, i4);
    }

    @Override
    public final void x(kg9 kg9Var) {
        kg9Var.a.setTranslationZ(0.0f);
        kg9Var.a.setBackground(null);
    }
}
