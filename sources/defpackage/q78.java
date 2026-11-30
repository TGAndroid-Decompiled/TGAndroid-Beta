package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class q78 extends lbb {
    public final cfb I;
    public final m88 J;

    public q78(m88 m88Var, Context context, s78 s78Var, g63 g63Var, cfb cfbVar) {
        super(context, s78Var, g63Var);
        this.J = m88Var;
        this.I = cfbVar;
    }

    @Override
    public final void b(boolean z) {
        i88 i88Var = this.J.A1;
        if (i88Var != null) {
            cfb cfbVar = ((teb) i88Var).d;
            cfbVar.i1 = z;
            cfbVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
