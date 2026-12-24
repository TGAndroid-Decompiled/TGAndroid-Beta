package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class sb6 extends fs9 {
    public final Bitmap I;
    public final ft8 J;

    public sb6(ft8 ft8Var, Context context, he8 he8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, he8Var, bitmap, null, null);
        this.J = ft8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(v31 v31Var) {
        int indexOf = v31.a.indexOf(v31Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        ft8 ft8Var = this.J;
        ft8Var.X0.b(indexOf);
        ft8Var.s(v31Var);
    }
}
