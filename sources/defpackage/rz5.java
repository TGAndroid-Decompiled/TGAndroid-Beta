package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class rz5 extends xc9 {
    public final Bitmap F;
    public final he8 G;

    public rz5(he8 he8Var, Context context, kz7 kz7Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, kz7Var, bitmap, null, null);
        this.G = he8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        he8 he8Var = this.G;
        he8Var.d1.b(indexOf);
        he8Var.s(w01Var);
    }
}
