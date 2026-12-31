package defpackage;

import android.content.Context;
public final class p6a extends y6a {
    public final q6a O;

    public p6a(q6a q6aVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.O = q6aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        q6a q6aVar = this.O;
        q6aVar.j2 = pm.M(78.0f) + measuredHeight;
        q6aVar.i2.G();
    }
}
