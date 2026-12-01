package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class mz7 extends cc9 {
    public final Context c;
    public final oz7 d;

    public mz7(oz7 oz7Var, Context context) {
        this.d = oz7Var;
        this.c = context;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        float f;
        nz7 nz7Var = (nz7) zc9Var.a;
        ViewGroup.LayoutParams layoutParams = nz7Var.getLayoutParams();
        oz7 oz7Var = this.d;
        layoutParams.height = ((oz7Var.getHeight() - oz7Var.getPaddingTop()) - oz7Var.getPaddingBottom()) / 2;
        kb8 kb8Var = oz7Var.i3;
        if (kb8Var != null) {
            nz7Var.a = kb8Var.b(i);
            nz7Var.invalidate();
            if (oz7Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            nz7Var.b = f;
            nz7Var.invalidate();
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new zc9(new nz7(this.d, this.c));
    }
}
