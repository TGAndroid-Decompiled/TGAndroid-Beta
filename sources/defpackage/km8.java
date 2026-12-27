package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class km8 extends nsb {
    public final ewb L;
    public final fn8 M;

    public km8(fn8 fn8Var, Context context, mm8 mm8Var, ua3 ua3Var, ewb ewbVar) {
        super(context, mm8Var, ua3Var);
        this.M = fn8Var;
        this.L = ewbVar;
    }

    @Override
    public final void b(boolean z) {
        bn8 bn8Var = this.M.u1;
        if (bn8Var != null) {
            ewb ewbVar = ((vvb) bn8Var).d;
            ewbVar.l1 = z;
            ewbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
