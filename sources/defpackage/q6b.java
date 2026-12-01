package defpackage;

import android.content.Context;
public final class q6b extends c6b {
    public jp1 E;
    public final int w;
    public final int x;
    public int y;

    public q6b(Context context, int i, int i2, yf0 yf0Var, int i3) {
        super(context, i2, yf0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(e6b e6bVar) {
        int i;
        if (e6bVar != null && (i = this.y) >= 0) {
            e6bVar.a(this.w, this.x, i, this.E);
        }
    }
}
