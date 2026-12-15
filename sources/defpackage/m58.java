package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class m58 extends pj9 {
    public final blb F;

    public m58(blb blbVar, Context context, c68 c68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context, c68Var, bitmap, bitmap2, cn0Var);
        this.F = blbVar;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        blb blbVar = this.F;
        blbVar.L0.b(indexOf);
        blbVar.s(e21Var);
    }
}
