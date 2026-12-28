package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ge8 extends chb {
    public final qkb L;
    public final bf8 M;

    public ge8(bf8 bf8Var, Context context, ie8 ie8Var, x73 x73Var, qkb qkbVar) {
        super(context, ie8Var, x73Var);
        this.M = bf8Var;
        this.L = qkbVar;
    }

    @Override
    public final void b(boolean z) {
        xe8 xe8Var = this.M.u1;
        if (xe8Var != null) {
            qkb qkbVar = ((hkb) xe8Var).d;
            qkbVar.l1 = z;
            qkbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
