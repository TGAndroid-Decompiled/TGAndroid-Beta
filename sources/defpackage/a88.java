package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class a88 extends sbb {
    public final lfb I;
    public final x88 J;

    public a88(x88 x88Var, Context context, c88 c88Var, f73 f73Var, lfb lfbVar) {
        super(context, c88Var, f73Var);
        this.J = x88Var;
        this.I = lfbVar;
    }

    @Override
    public final void b(boolean z) {
        s88 s88Var = this.J.G1;
        if (s88Var != null) {
            lfb lfbVar = ((cfb) s88Var).d;
            lfbVar.i1 = z;
            lfbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
