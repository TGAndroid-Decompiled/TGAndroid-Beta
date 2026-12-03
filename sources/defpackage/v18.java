package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class v18 extends yf9 {
    public final rgb F;

    public v18(rgb rgbVar, Context context, l28 l28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context, l28Var, bitmap, bitmap2, qm0Var);
        this.F = rgbVar;
    }

    @Override
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        rgb rgbVar = this.F;
        rgbVar.e1.b(indexOf);
        rgbVar.s(t11Var);
    }
}
