package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class sc8 extends fr9 {
    public final ytb I;

    public sc8(ytb ytbVar, Context context, hd8 hd8Var, Bitmap bitmap, Bitmap bitmap2, so0 so0Var) {
        super(context, hd8Var, bitmap, bitmap2, so0Var);
        this.I = ytbVar;
    }

    @Override
    public final void g(t31 t31Var) {
        int indexOf = t31.a.indexOf(t31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        ytb ytbVar = this.I;
        ytbVar.O0.b(indexOf);
        ytbVar.s(t31Var);
    }
}
