package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class om8 extends tsb {
    public final lwb L;
    public final jn8 M;

    public om8(jn8 jn8Var, Context context, qm8 qm8Var, cb3 cb3Var, lwb lwbVar) {
        super(context, qm8Var, cb3Var);
        this.M = jn8Var;
        this.L = lwbVar;
    }

    @Override
    public final void b(boolean z) {
        fn8 fn8Var = this.M.u1;
        if (fn8Var != null) {
            lwb lwbVar = ((cwb) fn8Var).d;
            lwbVar.l1 = z;
            lwbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
