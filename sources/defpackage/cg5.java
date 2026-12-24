package defpackage;

import android.view.View;
public final class cg5 extends rg5 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (bm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
