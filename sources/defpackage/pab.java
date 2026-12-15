package defpackage;

import android.content.Context;
public final class pab extends ag9 {
    public int g3;
    public final pbb h3;

    public pab(pbb pbbVar, Context context) {
        super(context, null);
        this.h3 = pbbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uab uabVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (uabVar = this.h3.X) != null) {
            uabVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
