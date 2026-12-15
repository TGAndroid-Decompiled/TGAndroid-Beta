package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class f56 extends rj9 {
    public final Bitmap F;
    public final bl8 G;

    public f56(bl8 bl8Var, Context context, e68 e68Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, e68Var, bitmap, null, null);
        this.G = bl8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        bl8 bl8Var = this.G;
        bl8Var.U0.b(indexOf);
        bl8Var.s(e21Var);
    }
}
