package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class b38 extends cf9 {
    public final sdb I;

    public b38(sdb sdbVar, Context context, q38 q38Var, Bitmap bitmap, Bitmap bitmap2, nn0 nn0Var) {
        super(context, q38Var, bitmap, bitmap2, nn0Var);
        this.I = sdbVar;
    }

    @Override
    public final void g(c21 c21Var) {
        int indexOf = c21.a.indexOf(c21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        sdb sdbVar = this.I;
        sdbVar.O0.b(indexOf);
        sdbVar.s(c21Var);
    }
}
