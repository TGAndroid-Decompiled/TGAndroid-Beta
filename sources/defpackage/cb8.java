package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class cb8 extends tbb {
    public final efb L;
    public final xb8 M;

    public cb8(xb8 xb8Var, Context context, eb8 eb8Var, j63 j63Var, efb efbVar) {
        super(context, eb8Var, j63Var);
        this.M = xb8Var;
        this.L = efbVar;
    }

    @Override
    public final void b(boolean z) {
        tb8 tb8Var = this.M.u1;
        if (tb8Var != null) {
            efb efbVar = ((web) tb8Var).d;
            efbVar.l1 = z;
            efbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
