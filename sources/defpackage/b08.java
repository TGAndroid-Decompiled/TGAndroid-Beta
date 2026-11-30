package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class b08 extends ee9 {
    public final ueb F;

    public b08(ueb uebVar, Context context, r08 r08Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context, r08Var, bitmap, bitmap2, tl0Var);
        this.F = uebVar;
    }

    @Override
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ueb uebVar = this.F;
        uebVar.a1.b(indexOf);
        uebVar.s(w01Var);
    }
}
