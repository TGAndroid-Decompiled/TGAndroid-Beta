package defpackage;

import android.content.Context;
import android.view.View;
public final class mwc extends lxc {
    public final ywc m0;

    public mwc(ywc ywcVar, Context context) {
        super(context);
        this.m0 = ywcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ywc ywcVar = this.m0;
        if (ywcVar.r > 0 && getMeasuredHeight() > ywcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ywcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ywc ywcVar = this.m0;
        ywcVar.c1(ywcVar.F0);
        ywcVar.d1(fArr);
    }
}
