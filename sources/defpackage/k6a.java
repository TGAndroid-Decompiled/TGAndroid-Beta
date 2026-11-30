package defpackage;

import android.content.Context;
public final class k6a extends t6a {
    public final l6a L;

    public k6a(l6a l6aVar, Context context, trb trbVar) {
        super(context, trbVar);
        this.L = l6aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        l6a l6aVar = this.L;
        l6aVar.k2 = hl.M(78.0f) + measuredHeight;
        l6aVar.j2.G();
    }
}
