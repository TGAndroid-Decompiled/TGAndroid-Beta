package defpackage;

import android.content.Context;
public final class tab extends eg9 {
    public int g3;
    public final tbb h3;

    public tab(tbb tbbVar, Context context) {
        super(context, null);
        this.h3 = tbbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yab yabVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (yabVar = this.h3.X) != null) {
            yabVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
