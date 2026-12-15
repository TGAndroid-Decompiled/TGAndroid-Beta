package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ie8 extends vib {
    public final nmb I;
    public final ef8 J;

    public ie8(ef8 ef8Var, Context context, ke8 ke8Var, s83 s83Var, nmb nmbVar) {
        super(context, ke8Var, s83Var);
        this.J = ef8Var;
        this.I = nmbVar;
    }

    @Override
    public final void b(boolean z) {
        af8 af8Var = this.J.r1;
        if (af8Var != null) {
            nmb nmbVar = ((emb) af8Var).d;
            nmbVar.i1 = z;
            nmbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
