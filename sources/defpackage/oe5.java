package defpackage;

import android.view.View;
public final class oe5 extends gh5 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (am.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(am.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
