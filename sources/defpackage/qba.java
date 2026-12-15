package defpackage;

import android.content.Context;
public final class qba extends zba {
    public final rba L;

    public qba(rba rbaVar, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.L = rbaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        rba rbaVar = this.L;
        rbaVar.g2 = bm.M(78.0f) + measuredHeight;
        rbaVar.f2.G();
    }
}
