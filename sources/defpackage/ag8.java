package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class ag8 extends ykb {
    public final qob I;
    public final vg8 J;

    public ag8(vg8 vg8Var, Context context, cg8 cg8Var, n83 n83Var, qob qobVar) {
        super(context, cg8Var, n83Var);
        this.J = vg8Var;
        this.I = qobVar;
    }

    @Override
    public final void b(boolean z) {
        rg8 rg8Var = this.J.r1;
        if (rg8Var != null) {
            qob qobVar = ((hob) rg8Var).d;
            qobVar.i1 = z;
            qobVar.U();
        }
    }

    @Override
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
