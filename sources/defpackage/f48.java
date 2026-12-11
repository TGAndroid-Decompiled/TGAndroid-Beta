package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class f48 extends ji9 {
    public final fjb F;

    public f48(fjb fjbVar, Context context, x48 x48Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, x48Var, bitmap, bitmap2, cn0Var);
        this.F = fjbVar;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        fjb fjbVar = this.F;
        fjbVar.K0.b(indexOf);
        fjbVar.s(e21Var);
    }
}
