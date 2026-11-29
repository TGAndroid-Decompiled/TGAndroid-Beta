package defpackage;

import android.content.Context;
public final class o4b extends a4b {
    public vp1 E;
    public final int w;
    public final int x;
    public int y;

    public o4b(Context context, int i, int i2, og0 og0Var, int i3) {
        super(context, i2, og0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(c4b c4bVar) {
        int i;
        if (c4bVar != null && (i = this.y) >= 0) {
            c4bVar.a(this.w, this.x, i, this.E);
        }
    }
}
