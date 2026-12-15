package defpackage;

import android.content.Context;
public final class tba extends cca {
    public final uba L;

    public tba(uba ubaVar, Context context, cyb cybVar) {
        super(context, cybVar);
        this.L = ubaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        uba ubaVar = this.L;
        ubaVar.g2 = bm.M(78.0f) + measuredHeight;
        ubaVar.f2.G();
    }
}
