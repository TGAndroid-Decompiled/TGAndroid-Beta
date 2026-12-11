package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class dd8 extends chb {
    public final ukb I;
    public final zd8 J;

    public dd8(zd8 zd8Var, Context context, fd8 fd8Var, e83 e83Var, ukb ukbVar) {
        super(context, fd8Var, e83Var);
        this.J = zd8Var;
        this.I = ukbVar;
    }

    @Override
    public final void b(boolean z) {
        vd8 vd8Var = this.J.q1;
        if (vd8Var != null) {
            ukb ukbVar = ((lkb) vd8Var).d;
            ukbVar.i1 = z;
            ukbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
