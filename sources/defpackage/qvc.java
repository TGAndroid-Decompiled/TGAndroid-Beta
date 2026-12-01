package defpackage;

import android.content.Context;
import android.view.View;
public final class qvc extends owc {
    public final cwc m0;

    public qvc(cwc cwcVar, Context context) {
        super(context);
        this.m0 = cwcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        cwc cwcVar = this.m0;
        if (cwcVar.r > 0 && getMeasuredHeight() > cwcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, cwcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        cwc cwcVar = this.m0;
        cwcVar.b1(cwcVar.F0);
        cwcVar.c1(fArr);
    }
}
