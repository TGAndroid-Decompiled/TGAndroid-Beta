package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ga8 extends gn9 {
    public final Context c;
    public final ia8 d;

    public ga8(ia8 ia8Var, Context context) {
        this.d = ia8Var;
        this.c = context;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        float f;
        ha8 ha8Var = (ha8) co9Var.a;
        ViewGroup.LayoutParams layoutParams = ha8Var.getLayoutParams();
        ia8 ia8Var = this.d;
        layoutParams.height = ((ia8Var.getHeight() - ia8Var.getPaddingTop()) - ia8Var.getPaddingBottom()) / 2;
        jm8 jm8Var = ia8Var.m3;
        if (jm8Var != null) {
            ha8Var.a = jm8Var.b(i);
            ha8Var.invalidate();
            if (ia8Var.l3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ha8Var.b = f;
            ha8Var.invalidate();
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new ha8(this.d, this.c));
    }
}
