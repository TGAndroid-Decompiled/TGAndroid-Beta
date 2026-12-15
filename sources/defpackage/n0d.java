package defpackage;

import android.content.Context;
import android.view.View;
public final class n0d extends l1d {
    public final z0d m0;

    public n0d(z0d z0dVar, Context context) {
        super(context);
        this.m0 = z0dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        z0d z0dVar = this.m0;
        if (z0dVar.r > 0 && getMeasuredHeight() > z0dVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, z0dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        z0d z0dVar = this.m0;
        z0dVar.d1(z0dVar.F0);
        z0dVar.e1(fArr);
    }
}
