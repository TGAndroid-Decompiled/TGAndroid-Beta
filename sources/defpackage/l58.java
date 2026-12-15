package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class l58 extends oj9 {
    public final ykb F;

    public l58(ykb ykbVar, Context context, b68 b68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, b68Var, bitmap, bitmap2, cn0Var);
        this.F = ykbVar;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ykb ykbVar = this.F;
        ykbVar.L0.b(indexOf);
        ykbVar.s(e21Var);
    }
}
