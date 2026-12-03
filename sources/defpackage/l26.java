package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class l26 extends yf9 {
    public final Bitmap F;
    public final jh8 G;

    public l26(jh8 jh8Var, Context context, l28 l28Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, l28Var, bitmap, null, null);
        this.G = jh8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        jh8 jh8Var = this.G;
        jh8Var.n1.b(indexOf);
        jh8Var.s(t11Var);
    }
}
