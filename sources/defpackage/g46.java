package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class g46 extends si9 {
    public final Bitmap F;
    public final ek8 G;

    public g46(ek8 ek8Var, Context context, i58 i58Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, i58Var, bitmap, null, null);
        this.G = ek8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        ek8 ek8Var = this.G;
        ek8Var.T0.b(indexOf);
        ek8Var.s(e21Var);
    }
}
