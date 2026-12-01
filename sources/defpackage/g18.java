package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class g18 extends jf9 {
    public final zfb F;

    public g18(zfb zfbVar, Context context, w18 w18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context, w18Var, bitmap, bitmap2, em0Var);
        this.F = zfbVar;
    }

    @Override
    public final void g(h11 h11Var) {
        int indexOf = h11.a.indexOf(h11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        zfb zfbVar = this.F;
        zfbVar.a1.b(indexOf);
        zfbVar.s(h11Var);
    }
}
