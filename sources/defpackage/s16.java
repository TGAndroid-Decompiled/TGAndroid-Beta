package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class s16 extends if9 {
    public final Bitmap F;
    public final tg8 G;

    public s16(tg8 tg8Var, Context context, v18 v18Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, v18Var, bitmap, null, null);
        this.G = tg8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        tg8 tg8Var = this.G;
        tg8Var.j1.b(indexOf);
        tg8Var.s(h11Var);
    }
}
