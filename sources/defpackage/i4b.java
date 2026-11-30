package defpackage;

import android.content.Context;
public final class i4b extends u3b {
    public xo1 E;
    public final int w;
    public final int x;
    public int y;

    public i4b(Context context, int i, int i2, of0 of0Var, int i3) {
        super(context, i2, of0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(w3b w3bVar) {
        int i;
        if (w3bVar != null && (i = this.y) >= 0) {
            w3bVar.a(this.w, this.x, i, this.E);
        }
    }
}
