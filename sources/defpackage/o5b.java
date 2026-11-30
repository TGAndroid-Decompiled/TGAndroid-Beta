package defpackage;

import android.content.Context;
public final class o5b extends a5b {
    public xo1 E;
    public final int w;
    public final int x;
    public int y;

    public o5b(Context context, int i, int i2, of0 of0Var, int i3) {
        super(context, i2, of0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(c5b c5bVar) {
        int i;
        if (c5bVar != null && (i = this.y) >= 0) {
            c5bVar.a(this.w, this.x, i, this.E);
        }
    }
}
