package defpackage;

import android.content.Context;
public final class u6b extends g6b {
    public jp1 E;
    public final int w;
    public final int x;
    public int y;

    public u6b(Context context, int i, int i2, yf0 yf0Var, int i3) {
        super(context, i2, yf0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(i6b i6bVar) {
        int i;
        if (i6bVar != null && (i = this.y) >= 0) {
            i6bVar.a(this.w, this.x, i, this.E);
        }
    }
}
