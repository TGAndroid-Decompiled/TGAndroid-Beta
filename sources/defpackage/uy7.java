package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class uy7 extends xc9 {
    public final ndb F;

    public uy7(ndb ndbVar, Context context, kz7 kz7Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context, kz7Var, bitmap, bitmap2, tl0Var);
        this.F = ndbVar;
    }

    @Override
    public final void g(w01 w01Var) {
        int indexOf = w01.a.indexOf(w01Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ndb ndbVar = this.F;
        ndbVar.U0.b(indexOf);
        ndbVar.s(w01Var);
    }
}
