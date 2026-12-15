package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class le8 extends ajb {
    public final smb I;
    public final hf8 J;

    public le8(hf8 hf8Var, Context context, ne8 ne8Var, s83 s83Var, smb smbVar) {
        super(context, ne8Var, s83Var);
        this.J = hf8Var;
        this.I = smbVar;
    }

    @Override
    public final void b(boolean z) {
        df8 df8Var = this.J.r1;
        if (df8Var != null) {
            smb smbVar = ((jmb) df8Var).d;
            smbVar.i1 = z;
            smbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
