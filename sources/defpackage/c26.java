package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class c26 extends cf9 {
    public final Bitmap I;
    public final oh8 J;

    public c26(oh8 oh8Var, Context context, q38 q38Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, q38Var, bitmap, null, null);
        this.J = oh8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(c21 c21Var) {
        int indexOf = c21.a.indexOf(c21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        oh8 oh8Var = this.J;
        oh8Var.X0.b(indexOf);
        oh8Var.s(c21Var);
    }
}
