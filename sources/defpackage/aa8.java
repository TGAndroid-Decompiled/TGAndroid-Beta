package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class aa8 extends vdb {
    public final nhb I;
    public final xa8 J;

    public aa8(xa8 xa8Var, Context context, ca8 ca8Var, d73 d73Var, nhb nhbVar) {
        super(context, ca8Var, d73Var);
        this.J = xa8Var;
        this.I = nhbVar;
    }

    @Override
    public final void b(boolean z) {
        sa8 sa8Var = this.J.G1;
        if (sa8Var != null) {
            nhb nhbVar = ((ehb) sa8Var).d;
            nhbVar.i1 = z;
            nhbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
