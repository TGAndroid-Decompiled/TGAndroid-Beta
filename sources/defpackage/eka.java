package defpackage;

import android.content.Context;
public final class eka extends nka {
    public final fka O;

    public eka(fka fkaVar, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.O = fkaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        fka fkaVar = this.O;
        fkaVar.j2 = cn.M(78.0f) + measuredHeight;
        fkaVar.i2.G();
    }
}
