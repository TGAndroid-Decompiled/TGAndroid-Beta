package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class md8 extends hhb {
    public final zkb I;
    public final ie8 J;

    public md8(ie8 ie8Var, Context context, od8 od8Var, g83 g83Var, zkb zkbVar) {
        super(context, od8Var, g83Var);
        this.J = ie8Var;
        this.I = zkbVar;
    }

    @Override
    public final void b(boolean z) {
        ee8 ee8Var = this.J.q1;
        if (ee8Var != null) {
            zkb zkbVar = ((qkb) ee8Var).d;
            zkbVar.i1 = z;
            zkbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
