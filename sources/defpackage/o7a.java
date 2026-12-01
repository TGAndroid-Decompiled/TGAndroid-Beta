package defpackage;

import android.content.Context;
public final class o7a extends x7a {
    public final p7a L;

    public o7a(p7a p7aVar, Context context, atb atbVar) {
        super(context, atbVar);
        this.L = p7aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        p7a p7aVar = this.L;
        p7aVar.g2 = gl.M(78.0f) + measuredHeight;
        p7aVar.f2.G();
    }
}
