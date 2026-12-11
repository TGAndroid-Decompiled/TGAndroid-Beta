package defpackage;

import android.content.Context;
public final class aab extends m9b {
    public fq1 E;
    public final int w;
    public final int x;
    public int y;

    public aab(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(o9b o9bVar) {
        int i;
        if (o9bVar != null && (i = this.y) >= 0) {
            o9bVar.a(this.w, this.x, i, this.E);
        }
    }
}
