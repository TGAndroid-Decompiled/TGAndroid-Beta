package defpackage;

import android.content.Context;
public final class iaa extends saa {
    public final jaa L;

    public iaa(jaa jaaVar, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.L = jaaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        jaa jaaVar = this.L;
        jaaVar.g2 = am.M(78.0f) + measuredHeight;
        jaaVar.f2.G();
    }
}
