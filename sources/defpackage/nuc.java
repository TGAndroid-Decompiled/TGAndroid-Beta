package defpackage;

import android.content.Context;
import android.view.View;
public final class nuc extends lvc {
    public final zuc m0;

    public nuc(zuc zucVar, Context context) {
        super(context);
        this.m0 = zucVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        zuc zucVar = this.m0;
        if (zucVar.r > 0 && getMeasuredHeight() > zucVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, zucVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        zuc zucVar = this.m0;
        zucVar.b1(zucVar.F0);
        zucVar.c1(fArr);
    }
}
