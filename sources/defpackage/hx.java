package defpackage;

import android.view.View;
public final class hx extends w42 {
    public boolean g0;

    @Override
    public final void onMeasure(int i, int i2) {
        this.g0 = true;
        setOffsetY(View.MeasureSpec.getSize(i2) * 0.4f);
        this.g0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - cm.M(56.0f)) - cm.m, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (!this.g0) {
            super.requestLayout();
        }
    }
}
