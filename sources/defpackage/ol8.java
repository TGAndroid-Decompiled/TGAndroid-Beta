package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ol8 extends vrb {
    public final nvb L;
    public final jm8 M;

    public ol8(jm8 jm8Var, Context context, ql8 ql8Var, ab3 ab3Var, nvb nvbVar) {
        super(context, ql8Var, ab3Var);
        this.M = jm8Var;
        this.L = nvbVar;
    }

    @Override
    public final void b(boolean z) {
        fm8 fm8Var = this.M.u1;
        if (fm8Var != null) {
            nvb nvbVar = ((evb) fm8Var).d;
            nvbVar.l1 = z;
            nvbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
