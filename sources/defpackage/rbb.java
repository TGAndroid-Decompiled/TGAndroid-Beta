package defpackage;

import android.content.Context;
public final class rbb extends dbb {
    public jq1 H;
    public final int w;
    public final int x;
    public int y;

    public rbb(Context context, int i, int i2, mh0 mh0Var, int i3) {
        super(context, i2, mh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(fbb fbbVar) {
        int i;
        if (fbbVar != null && (i = this.y) >= 0) {
            fbbVar.a(this.w, this.x, i, this.H);
        }
    }
}
