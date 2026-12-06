package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class b36 extends ph9 {
    public final Bitmap F;
    public final zi8 G;

    public b36(zi8 zi8Var, Context context, a48 a48Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, a48Var, bitmap, null, null);
        this.G = zi8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(z11 z11Var) {
        int indexOf = z11.a.indexOf(z11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        zi8 zi8Var = this.G;
        zi8Var.T0.b(indexOf);
        zi8Var.s(z11Var);
    }
}
