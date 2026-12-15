package defpackage;

import android.content.Context;
public final class vab extends gg9 {
    public int g3;
    public final vbb h3;

    public vab(vbb vbbVar, Context context) {
        super(context, null);
        this.h3 = vbbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        abb abbVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (abbVar = this.h3.X) != null) {
            abbVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
