package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class iz7 extends yb9 {
    public final Context c;
    public final kz7 d;

    public iz7(kz7 kz7Var, Context context) {
        this.d = kz7Var;
        this.c = context;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        float f;
        jz7 jz7Var = (jz7) vc9Var.a;
        ViewGroup.LayoutParams layoutParams = jz7Var.getLayoutParams();
        kz7 kz7Var = this.d;
        layoutParams.height = ((kz7Var.getHeight() - kz7Var.getPaddingTop()) - kz7Var.getPaddingBottom()) / 2;
        gb8 gb8Var = kz7Var.i3;
        if (gb8Var != null) {
            jz7Var.a = gb8Var.b(i);
            jz7Var.invalidate();
            if (kz7Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            jz7Var.b = f;
            jz7Var.invalidate();
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        return new vc9(new jz7(this.d, this.c));
    }
}
