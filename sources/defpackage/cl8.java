package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class cl8 extends rqb {
    public final kub L;
    public final xl8 M;

    public cl8(xl8 xl8Var, Context context, el8 el8Var, y93 y93Var, kub kubVar) {
        super(context, el8Var, y93Var);
        this.M = xl8Var;
        this.L = kubVar;
    }

    @Override
    public final void b(boolean z) {
        tl8 tl8Var = this.M.u1;
        if (tl8Var != null) {
            kub kubVar = ((bub) tl8Var).d;
            kubVar.l1 = z;
            kubVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
