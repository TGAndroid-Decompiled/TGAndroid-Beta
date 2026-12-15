package defpackage;

import android.content.Context;
public final class tbb extends fbb {
    public eq1 E;
    public final int w;
    public final int x;
    public int y;

    public tbb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(hbb hbbVar) {
        int i;
        if (hbbVar != null && (i = this.y) >= 0) {
            hbbVar.a(this.w, this.x, i, this.E);
        }
    }
}
