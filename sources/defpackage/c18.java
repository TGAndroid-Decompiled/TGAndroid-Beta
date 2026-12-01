package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class c18 extends ff9 {
    public final vfb F;

    public c18(vfb vfbVar, Context context, s18 s18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context, s18Var, bitmap, bitmap2, em0Var);
        this.F = vfbVar;
    }

    @Override
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        vfb vfbVar = this.F;
        vfbVar.a1.b(indexOf);
        vfbVar.s(h11Var);
    }
}
