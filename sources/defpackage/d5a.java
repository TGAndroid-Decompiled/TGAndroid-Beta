package defpackage;

import android.content.Context;
public final class d5a extends m5a {
    public final e5a L;

    public d5a(e5a e5aVar, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.L = e5aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        e5a e5aVar = this.L;
        e5aVar.k2 = gl.M(78.0f) + measuredHeight;
        e5aVar.j2.G();
    }
}
