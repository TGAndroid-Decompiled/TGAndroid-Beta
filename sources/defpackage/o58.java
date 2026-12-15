package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class o58 extends rj9 {
    public final dlb F;

    public o58(dlb dlbVar, Context context, e68 e68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, e68Var, bitmap, bitmap2, cn0Var);
        this.F = dlbVar;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        dlb dlbVar = this.F;
        dlbVar.L0.b(indexOf);
        dlbVar.s(e21Var);
    }
}
