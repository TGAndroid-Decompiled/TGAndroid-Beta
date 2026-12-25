package defpackage;

import android.view.View;
public final class nl5 extends cm5 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (cn.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
