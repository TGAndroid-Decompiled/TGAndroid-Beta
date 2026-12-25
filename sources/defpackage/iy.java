package defpackage;

import android.view.View;
public final class iy extends r52 {
    public boolean g0;

    @Override
    public final void onMeasure(int i, int i2) {
        this.g0 = true;
        setOffsetY(View.MeasureSpec.getSize(i2) * 0.4f);
        this.g0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - cn.M(56.0f)) - cn.m, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (!this.g0) {
            super.requestLayout();
        }
    }
}
