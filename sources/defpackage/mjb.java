package defpackage;

import android.content.Context;
public final class mjb extends yib {
    public ar1 H;
    public final int w;
    public final int x;
    public int y;

    public mjb(Context context, int i, int i2, hh0 hh0Var, int i3) {
        super(context, i2, hh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(ajb ajbVar) {
        int i;
        if (ajbVar != null && (i = this.y) >= 0) {
            ajbVar.a(this.w, this.x, i, this.H);
        }
    }
}
