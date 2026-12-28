package defpackage;

import android.content.Context;
import android.view.View;
public final class pnf extends oof {
    public final cof q0;

    public pnf(cof cofVar, Context context) {
        super(context);
        this.q0 = cofVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        cof cofVar = this.q0;
        if (cofVar.r > 0 && getMeasuredHeight() > cofVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, cofVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        cof cofVar = this.q0;
        cofVar.n1(cofVar.I0);
        cofVar.o1(fArr);
    }
}
