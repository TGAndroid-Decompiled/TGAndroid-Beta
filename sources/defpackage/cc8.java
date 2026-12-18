package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class cc8 extends nq9 {
    public final vsb I;

    public cc8(vsb vsbVar, Context context, sc8 sc8Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context, sc8Var, bitmap, bitmap2, tn0Var);
        this.I = vsbVar;
    }

    @Override
    public final void g(v21 v21Var) {
        int indexOf = v21.a.indexOf(v21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        vsb vsbVar = this.I;
        vsbVar.O0.b(indexOf);
        vsbVar.s(v21Var);
    }
}
