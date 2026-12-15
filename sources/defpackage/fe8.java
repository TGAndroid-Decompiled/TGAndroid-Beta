package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class fe8 extends oib {
    public final gmb I;
    public final bf8 J;

    public fe8(bf8 bf8Var, Context context, he8 he8Var, s83 s83Var, gmb gmbVar) {
        super(context, he8Var, s83Var);
        this.J = bf8Var;
        this.I = gmbVar;
    }

    @Override
    public final void b(boolean z) {
        xe8 xe8Var = this.J.r1;
        if (xe8Var != null) {
            gmb gmbVar = ((xlb) xe8Var).d;
            gmbVar.i1 = z;
            gmbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
