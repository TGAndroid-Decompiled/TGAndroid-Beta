package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class n56 extends mk9 {
    public final Bitmap I;
    public final jm8 J;

    public n56(jm8 jm8Var, Context context, a88 a88Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, a88Var, bitmap, null, null);
        this.J = jm8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(o21 o21Var) {
        int indexOf = o21.a.indexOf(o21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        jm8 jm8Var = this.J;
        jm8Var.X0.b(indexOf);
        jm8Var.s(o21Var);
    }
}
