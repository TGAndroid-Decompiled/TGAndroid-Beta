package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class i58 extends lj9 {
    public final rkb F;

    public i58(rkb rkbVar, Context context, y58 y58Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, y58Var, bitmap, bitmap2, cn0Var);
        this.F = rkbVar;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        rkb rkbVar = this.F;
        rkbVar.L0.b(indexOf);
        rkbVar.s(e21Var);
    }
}
