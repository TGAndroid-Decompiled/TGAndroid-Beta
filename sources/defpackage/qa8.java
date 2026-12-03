package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class qa8 extends oeb {
    public final gib I;
    public final nb8 J;

    public qa8(nb8 nb8Var, Context context, sa8 sa8Var, w73 w73Var, gib gibVar) {
        super(context, sa8Var, w73Var);
        this.J = nb8Var;
        this.I = gibVar;
    }

    @Override
    public final void b(boolean z) {
        ib8 ib8Var = this.J.K1;
        if (ib8Var != null) {
            gib gibVar = ((xhb) ib8Var).d;
            gibVar.i1 = z;
            gibVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
