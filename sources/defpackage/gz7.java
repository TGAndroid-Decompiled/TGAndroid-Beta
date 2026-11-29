package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class gz7 extends hd9 {
    public final wdb F;

    public gz7(wdb wdbVar, Context context, wz7 wz7Var, Bitmap bitmap, Bitmap bitmap2, tm0 tm0Var) {
        super(context, wz7Var, bitmap, bitmap2, tm0Var);
        this.F = wdbVar;
    }

    @Override
    public final void g(v11 v11Var) {
        int indexOf = v11.a.indexOf(v11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        wdb wdbVar = this.F;
        wdbVar.a1.b(indexOf);
        wdbVar.s(v11Var);
    }
}
