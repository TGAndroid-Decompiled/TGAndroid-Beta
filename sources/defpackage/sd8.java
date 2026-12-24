package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class sd8 extends fs9 {
    public final xub I;

    public sd8(xub xubVar, Context context, he8 he8Var, Bitmap bitmap, Bitmap bitmap2, to0 to0Var) {
        super(context, he8Var, bitmap, bitmap2, to0Var);
        this.I = xubVar;
    }

    @Override
    public final void g(v31 v31Var) {
        int indexOf = v31.a.indexOf(v31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        xub xubVar = this.I;
        xubVar.O0.b(indexOf);
        xubVar.s(v31Var);
    }
}
