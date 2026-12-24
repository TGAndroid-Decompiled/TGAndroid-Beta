package defpackage;

import android.content.Context;
public final class oda extends xda {
    public final pda L;

    public oda(pda pdaVar, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.L = pdaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        pda pdaVar = this.L;
        pdaVar.g2 = bm.M(78.0f) + measuredHeight;
        pdaVar.f2.G();
    }
}
