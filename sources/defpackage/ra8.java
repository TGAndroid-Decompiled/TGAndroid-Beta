package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ra8 extends peb {
    public final hib I;
    public final ob8 J;

    public ra8(ob8 ob8Var, Context context, ta8 ta8Var, w73 w73Var, hib hibVar) {
        super(context, ta8Var, w73Var);
        this.J = ob8Var;
        this.I = hibVar;
    }

    @Override
    public final void b(boolean z) {
        jb8 jb8Var = this.J.K1;
        if (jb8Var != null) {
            hib hibVar = ((yhb) jb8Var).d;
            hibVar.i1 = z;
            hibVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
