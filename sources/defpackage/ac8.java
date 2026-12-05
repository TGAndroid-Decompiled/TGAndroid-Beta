package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ac8 extends dgb {
    public final ujb I;
    public final wc8 J;

    public ac8(wc8 wc8Var, Context context, dc8 dc8Var, w73 w73Var, ujb ujbVar) {
        super(context, dc8Var, w73Var);
        this.J = wc8Var;
        this.I = ujbVar;
    }

    @Override
    public final void b(boolean z) {
        sc8 sc8Var = this.J.K1;
        if (sc8Var != null) {
            ujb ujbVar = ((ljb) sc8Var).d;
            ujbVar.i1 = z;
            ujbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
