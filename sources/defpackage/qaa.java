package defpackage;

import android.content.Context;
public final class qaa extends zaa {
    public final raa L;

    public qaa(raa raaVar, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.L = raaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        raa raaVar = this.L;
        raaVar.g2 = bm.M(78.0f) + measuredHeight;
        raaVar.f2.G();
    }
}
