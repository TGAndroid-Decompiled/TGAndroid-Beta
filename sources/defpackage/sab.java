package defpackage;

import android.content.Context;
public final class sab extends dg9 {
    public int g3;
    public final sbb h3;

    public sab(sbb sbbVar, Context context) {
        super(context, null);
        this.h3 = sbbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xab xabVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (xabVar = this.h3.X) != null) {
            xabVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
