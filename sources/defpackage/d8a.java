package defpackage;

import android.content.Context;
public final class d8a extends m8a {
    public final e8a L;

    public d8a(e8a e8aVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.L = e8aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        e8a e8aVar = this.L;
        e8aVar.g2 = pl.M(78.0f) + measuredHeight;
        e8aVar.f2.G();
    }
}
