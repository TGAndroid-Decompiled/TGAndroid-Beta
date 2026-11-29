package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class m06 extends hd9 {
    public final Bitmap F;
    public final re8 G;

    public m06(re8 re8Var, Context context, wz7 wz7Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, wz7Var, bitmap, null, null);
        this.G = re8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(v11 v11Var) {
        int indexOf = v11.a.indexOf(v11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        re8 re8Var = this.G;
        re8Var.j1.b(indexOf);
        re8Var.s(v11Var);
    }
}
