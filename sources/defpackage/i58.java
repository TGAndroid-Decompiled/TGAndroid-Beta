package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class i58 extends gi9 {
    public final Context c;
    public final k58 d;

    public i58(k58 k58Var, Context context) {
        this.d = k58Var;
        this.c = context;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        float f;
        j58 j58Var = (j58) cj9Var.a;
        ViewGroup.LayoutParams layoutParams = j58Var.getLayoutParams();
        k58 k58Var = this.d;
        layoutParams.height = ((k58Var.getHeight() - k58Var.getPaddingTop()) - k58Var.getPaddingBottom()) / 2;
        hh8 hh8Var = k58Var.i3;
        if (hh8Var != null) {
            j58Var.a = hh8Var.b(i);
            j58Var.invalidate();
            if (k58Var.h3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            j58Var.b = f;
            j58Var.invalidate();
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new j58(this.d, this.c));
    }
}
