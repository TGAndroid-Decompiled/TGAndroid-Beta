package defpackage;

import android.content.Context;
public final class k7a extends t7a {
    public final l7a L;

    public k7a(l7a l7aVar, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.L = l7aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        l7a l7aVar = this.L;
        l7aVar.g2 = gl.M(78.0f) + measuredHeight;
        l7aVar.f2.G();
    }
}
