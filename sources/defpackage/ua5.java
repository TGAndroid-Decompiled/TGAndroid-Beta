package defpackage;

import android.view.View;
public final class ua5 extends nd5 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (hm.O1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
