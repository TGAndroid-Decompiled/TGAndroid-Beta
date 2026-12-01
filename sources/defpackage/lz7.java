package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class lz7 extends bc9 {
    public final Context c;
    public final nz7 d;

    public lz7(nz7 nz7Var, Context context) {
        this.d = nz7Var;
        this.c = context;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        float f;
        mz7 mz7Var = (mz7) yc9Var.a;
        ViewGroup.LayoutParams layoutParams = mz7Var.getLayoutParams();
        nz7 nz7Var = this.d;
        layoutParams.height = ((nz7Var.getHeight() - nz7Var.getPaddingTop()) - nz7Var.getPaddingBottom()) / 2;
        jb8 jb8Var = nz7Var.i3;
        if (jb8Var != null) {
            mz7Var.a = jb8Var.b(i);
            mz7Var.invalidate();
            if (nz7Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            mz7Var.b = f;
            mz7Var.invalidate();
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new yc9(new mz7(this.d, this.c));
    }
}
