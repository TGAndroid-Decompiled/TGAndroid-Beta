package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ja6 extends nq9 {
    public final Bitmap I;
    public final sr8 J;

    public ja6(sr8 sr8Var, Context context, sc8 sc8Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, sc8Var, bitmap, null, null);
        this.J = sr8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(v21 v21Var) {
        int indexOf = v21.a.indexOf(v21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        sr8 sr8Var = this.J;
        sr8Var.X0.b(indexOf);
        sr8Var.s(v21Var);
    }
}
