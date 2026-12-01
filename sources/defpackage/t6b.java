package defpackage;

import android.content.Context;
public final class t6b extends f6b {
    public jp1 E;
    public final int w;
    public final int x;
    public int y;

    public t6b(Context context, int i, int i2, yf0 yf0Var, int i3) {
        super(context, i2, yf0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(h6b h6bVar) {
        int i;
        if (h6bVar != null && (i = this.y) >= 0) {
            h6bVar.a(this.w, this.x, i, this.E);
        }
    }
}
