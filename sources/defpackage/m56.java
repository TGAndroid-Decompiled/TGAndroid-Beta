package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class m56 extends ui9 {
    public final Bitmap I;
    public final rk8 J;

    public m56(rk8 rk8Var, Context context, i68 i68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, i68Var, bitmap, null, null);
        this.J = rk8Var;
        this.I = bitmap2;
    }

    @Override
    public final void g(n21 n21Var) {
        int indexOf = n21.a.indexOf(n21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        rk8 rk8Var = this.J;
        rk8Var.X0.b(indexOf);
        rk8Var.s(n21Var);
    }
}
