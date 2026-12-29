package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class l78 extends mk9 {
    public final wkb I;

    public l78(wkb wkbVar, Context context, a88 a88Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context, a88Var, bitmap, bitmap2, tn0Var);
        this.I = wkbVar;
    }

    @Override
    public final void g(o21 o21Var) {
        int indexOf = o21.a.indexOf(o21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        wkb wkbVar = this.I;
        wkbVar.O0.b(indexOf);
        wkbVar.s(o21Var);
    }
}
