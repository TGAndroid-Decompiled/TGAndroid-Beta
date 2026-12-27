package defpackage;

import android.view.View;
public final class gl5 extends xn5 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (an.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
