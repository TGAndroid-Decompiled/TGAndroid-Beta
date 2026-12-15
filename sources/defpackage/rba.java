package defpackage;

import android.content.Context;
public final class rba extends aca {
    public final sba L;

    public rba(sba sbaVar, Context context, ayb aybVar) {
        super(context, aybVar);
        this.L = sbaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        sba sbaVar = this.L;
        sbaVar.g2 = bm.M(78.0f) + measuredHeight;
        sbaVar.f2.G();
    }
}
