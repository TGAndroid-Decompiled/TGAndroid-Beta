package defpackage;

import android.content.Context;
import android.view.View;
public final class a1d extends y1d {
    public final m1d m0;

    public a1d(m1d m1dVar, Context context) {
        super(context);
        this.m0 = m1dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        m1d m1dVar = this.m0;
        if (m1dVar.r > 0 && getMeasuredHeight() > m1dVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, m1dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        m1d m1dVar = this.m0;
        m1dVar.d1(m1dVar.F0);
        m1dVar.e1(fArr);
    }
}
