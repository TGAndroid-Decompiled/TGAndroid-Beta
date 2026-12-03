package defpackage;

import android.content.Context;
public final class m7b extends y6b {
    public wp1 E;
    public final int w;
    public final int x;
    public int y;

    public m7b(Context context, int i, int i2, lg0 lg0Var, int i3) {
        super(context, i2, lg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override
    public final void b(a7b a7bVar) {
        int i;
        if (a7bVar != null && (i = this.y) >= 0) {
            a7bVar.a(this.w, this.x, i, this.E);
        }
    }
}
