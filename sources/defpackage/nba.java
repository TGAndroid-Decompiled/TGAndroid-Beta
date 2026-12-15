package defpackage;

import android.content.Context;
public final class nba extends wba {
    public final oba L;

    public nba(oba obaVar, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.L = obaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        oba obaVar = this.L;
        obaVar.g2 = bm.M(78.0f) + measuredHeight;
        obaVar.f2.G();
    }
}
