package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class f18 extends if9 {
    public final yfb F;

    public f18(yfb yfbVar, Context context, v18 v18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context, v18Var, bitmap, bitmap2, em0Var);
        this.F = yfbVar;
    }

    @Override
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        yfb yfbVar = this.F;
        yfbVar.a1.b(indexOf);
        yfbVar.s(h11Var);
    }
}
