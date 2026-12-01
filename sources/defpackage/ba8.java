package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ba8 extends wdb {
    public final ohb I;
    public final ya8 J;

    public ba8(ya8 ya8Var, Context context, da8 da8Var, d73 d73Var, ohb ohbVar) {
        super(context, da8Var, d73Var);
        this.J = ya8Var;
        this.I = ohbVar;
    }

    @Override
    public final void b(boolean z) {
        ta8 ta8Var = this.J.G1;
        if (ta8Var != null) {
            ohb ohbVar = ((fhb) ta8Var).d;
            ohbVar.i1 = z;
            ohbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
