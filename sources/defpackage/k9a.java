package defpackage;

import android.content.Context;
public final class k9a extends t9a {
    public final l9a L;

    public k9a(l9a l9aVar, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.L = l9aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        l9a l9aVar = this.L;
        l9aVar.g2 = pl.M(78.0f) + measuredHeight;
        l9aVar.f2.G();
    }
}
