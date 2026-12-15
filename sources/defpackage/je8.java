package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class je8 extends yib {
    public final qmb I;
    public final ff8 J;

    public je8(ff8 ff8Var, Context context, le8 le8Var, s83 s83Var, qmb qmbVar) {
        super(context, le8Var, s83Var);
        this.J = ff8Var;
        this.I = qmbVar;
    }

    @Override
    public final void b(boolean z) {
        bf8 bf8Var = this.J.r1;
        if (bf8Var != null) {
            qmb qmbVar = ((hmb) bf8Var).d;
            qmbVar.i1 = z;
            qmbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
