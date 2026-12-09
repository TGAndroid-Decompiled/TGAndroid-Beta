package defpackage;

import android.content.Context;
import android.view.View;
public final class czc extends b0d {
    public final ozc m0;

    public czc(ozc ozcVar, Context context) {
        super(context);
        this.m0 = ozcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ozc ozcVar = this.m0;
        if (ozcVar.r > 0 && getMeasuredHeight() > ozcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ozcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ozc ozcVar = this.m0;
        ozcVar.c1(ozcVar.F0);
        ozcVar.d1(fArr);
    }
}
