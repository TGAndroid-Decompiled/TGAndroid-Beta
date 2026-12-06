package defpackage;

import android.content.Context;
import android.view.View;
public final class kyc extends jzc {
    public final wyc m0;

    public kyc(wyc wycVar, Context context) {
        super(context);
        this.m0 = wycVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        wyc wycVar = this.m0;
        if (wycVar.r > 0 && getMeasuredHeight() > wycVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, wycVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        wyc wycVar = this.m0;
        wycVar.c1(wycVar.F0);
        wycVar.d1(fArr);
    }
}
