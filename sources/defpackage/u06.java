package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class u06 extends ee9 {
    public final Bitmap F;
    public final pf8 G;

    public u06(pf8 pf8Var, Context context, r08 r08Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, r08Var, bitmap, null, null);
        this.G = pf8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        pf8 pf8Var = this.G;
        pf8Var.j1.b(indexOf);
        pf8Var.s(w01Var);
    }
}
