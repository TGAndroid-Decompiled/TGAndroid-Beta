package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class hc8 extends mgb {
    public final dkb I;
    public final dd8 J;

    public hc8(dd8 dd8Var, Context context, kc8 kc8Var, b83 b83Var, dkb dkbVar) {
        super(context, kc8Var, b83Var);
        this.J = dd8Var;
        this.I = dkbVar;
    }

    @Override
    public final void b(boolean z) {
        zc8 zc8Var = this.J.q1;
        if (zc8Var != null) {
            dkb dkbVar = ((ujb) zc8Var).d;
            dkbVar.i1 = z;
            dkbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
