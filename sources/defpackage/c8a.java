package defpackage;

import android.content.Context;
public final class c8a extends l8a {
    public final d8a L;

    public c8a(d8a d8aVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.L = d8aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        d8a d8aVar = this.L;
        d8aVar.g2 = ol.M(78.0f) + measuredHeight;
        d8aVar.f2.G();
    }
}
