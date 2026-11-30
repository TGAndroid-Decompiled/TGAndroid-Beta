package defpackage;

import android.view.View;
public final class iw extends n22 {
    public boolean d0;

    @Override
    public final void onMeasure(int i, int i2) {
        this.d0 = true;
        setOffsetY(View.MeasureSpec.getSize(i2) * 0.4f);
        this.d0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - gl.M(56.0f)) - gl.m, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (!this.d0) {
            super.requestLayout();
        }
    }
}
