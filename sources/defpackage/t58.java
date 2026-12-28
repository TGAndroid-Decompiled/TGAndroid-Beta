package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class t58 extends ui9 {
    public final bjb I;

    public t58(bjb bjbVar, Context context, i68 i68Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context, i68Var, bitmap, bitmap2, tn0Var);
        this.I = bjbVar;
    }

    @Override
    public final void g(n21 n21Var) {
        int indexOf = n21.a.indexOf(n21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        bjb bjbVar = this.I;
        bjbVar.O0.b(indexOf);
        bjbVar.s(n21Var);
    }
}
