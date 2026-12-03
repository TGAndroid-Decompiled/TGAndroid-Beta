package defpackage;

import android.content.Context;
import android.view.View;
public final class lwc extends kxc {
    public final xwc m0;

    public lwc(xwc xwcVar, Context context) {
        super(context);
        this.m0 = xwcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        xwc xwcVar = this.m0;
        if (xwcVar.r > 0 && getMeasuredHeight() > xwcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, xwcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        xwc xwcVar = this.m0;
        xwcVar.c1(xwcVar.F0);
        xwcVar.d1(fArr);
    }
}
