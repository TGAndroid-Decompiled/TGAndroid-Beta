package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class c56 extends oj9 {
    public final Bitmap F;
    public final yk8 G;

    public c56(yk8 yk8Var, Context context, b68 b68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, b68Var, bitmap, null, null);
        this.G = yk8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        yk8 yk8Var = this.G;
        yk8Var.U0.b(indexOf);
        yk8Var.s(e21Var);
    }
}
