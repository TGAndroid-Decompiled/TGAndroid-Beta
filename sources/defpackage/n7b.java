package defpackage;

import android.content.Context;
public final class n7b extends z6b {
    public yp1 E;
    public final int w;
    public final int x;
    public int y;

    public n7b(Context context, int i, int i2, mg0 mg0Var, int i3) {
        super(context, i2, mg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(b7b b7bVar) {
        int i;
        if (b7bVar != null && (i = this.y) >= 0) {
            b7bVar.a(this.w, this.x, i, this.E);
        }
    }
}
