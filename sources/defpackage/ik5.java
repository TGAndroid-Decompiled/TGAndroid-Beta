package defpackage;

import android.view.View;
public final class ik5 extends zm5 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (cm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
