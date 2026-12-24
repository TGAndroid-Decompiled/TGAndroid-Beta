package defpackage;

import android.content.Context;
public final class ndb extends zcb {
    public bq1 E;
    public final int w;
    public final int x;
    public int y;

    public ndb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(bdb bdbVar) {
        int i;
        if (bdbVar != null && (i = this.y) >= 0) {
            bdbVar.a(this.w, this.x, i, this.E);
        }
    }
}
