package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class hy7 extends xa9 {
    public final Context c;
    public final jy7 d;

    public hy7(jy7 jy7Var, Context context) {
        this.d = jy7Var;
        this.c = context;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        float f;
        iy7 iy7Var = (iy7) ub9Var.a;
        ViewGroup.LayoutParams layoutParams = iy7Var.getLayoutParams();
        jy7 jy7Var = this.d;
        layoutParams.height = ((jy7Var.getHeight() - jy7Var.getPaddingTop()) - jy7Var.getPaddingBottom()) / 2;
        fa8 fa8Var = jy7Var.i3;
        if (fa8Var != null) {
            iy7Var.a = fa8Var.b(i);
            iy7Var.invalidate();
            if (jy7Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            iy7Var.b = f;
            iy7Var.invalidate();
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ub9(new iy7(this.d, this.c));
    }
}
