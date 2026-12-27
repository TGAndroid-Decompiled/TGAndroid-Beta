package defpackage;

import android.content.Context;
public final class dlb extends pkb {
    public sr1 H;
    public final int w;
    public final int x;
    public int y;

    public dlb(Context context, int i, int i2, fi0 fi0Var, int i3) {
        super(context, i2, fi0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(rkb rkbVar) {
        int i;
        if (rkbVar != null && (i = this.y) >= 0) {
            rkbVar.a(this.w, this.x, i, this.H);
        }
    }
}
