package defpackage;

import android.content.Context;
public final class fab extends r9b {
    public iq1 E;
    public final int w;
    public final int x;
    public int y;

    public fab(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(t9b t9bVar) {
        int i;
        if (t9bVar != null && (i = this.y) >= 0) {
            t9bVar.a(this.w, this.x, i, this.E);
        }
    }
}
