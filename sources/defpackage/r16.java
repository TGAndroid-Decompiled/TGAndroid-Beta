package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class r16 extends jf9 {
    public final Bitmap F;
    public final ug8 G;

    public r16(ug8 ug8Var, Context context, w18 w18Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, w18Var, bitmap, null, null);
        this.G = ug8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        ug8 ug8Var = this.G;
        ug8Var.j1.b(indexOf);
        ug8Var.s(h11Var);
    }
}
