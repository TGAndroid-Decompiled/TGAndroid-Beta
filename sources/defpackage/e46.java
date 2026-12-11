package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class e46 extends ji9 {
    public final Bitmap F;
    public final vj8 G;

    public e46(vj8 vj8Var, Context context, x48 x48Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, x48Var, bitmap, null, null);
        this.G = vj8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        vj8 vj8Var = this.G;
        vj8Var.T0.b(indexOf);
        vj8Var.s(e21Var);
    }
}
