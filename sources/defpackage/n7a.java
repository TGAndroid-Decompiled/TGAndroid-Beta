package defpackage;

import android.content.Context;
public final class n7a extends w7a {
    public final o7a L;

    public n7a(o7a o7aVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.L = o7aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        o7a o7aVar = this.L;
        o7aVar.g2 = gl.M(78.0f) + measuredHeight;
        o7aVar.f2.G();
    }
}
