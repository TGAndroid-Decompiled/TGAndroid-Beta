package defpackage;

import android.content.Context;
public final class s4b extends f4b {
    public qp1 H;
    public final int w;
    public final int x;
    public int y;

    public s4b(Context context, int i, int i2, gh0 gh0Var, int i3) {
        super(context, i2, gh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(g4b g4bVar) {
        int i;
        if (g4bVar != null && (i = this.y) >= 0) {
            g4bVar.a(this.w, this.x, i, this.H);
        }
    }
}
