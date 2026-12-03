package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class n26 extends zf9 {
    public final Bitmap F;
    public final kh8 G;

    public n26(kh8 kh8Var, Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, m28Var, bitmap, null, null);
        this.G = kh8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        kh8 kh8Var = this.G;
        kh8Var.n1.b(indexOf);
        kh8Var.s(u11Var);
    }
}
