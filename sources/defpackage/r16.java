package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class r16 extends ff9 {
    public final Bitmap F;
    public final qg8 G;

    public r16(qg8 qg8Var, Context context, s18 s18Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, s18Var, bitmap, null, null);
        this.G = qg8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        qg8 qg8Var = this.G;
        qg8Var.j1.b(indexOf);
        qg8Var.s(h11Var);
    }
}
