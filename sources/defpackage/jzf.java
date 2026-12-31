package defpackage;

import android.content.Context;
import android.view.View;
public final class jzf extends i0g {
    public final wzf q0;

    public jzf(wzf wzfVar, Context context) {
        super(context);
        this.q0 = wzfVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        wzf wzfVar = this.q0;
        if (wzfVar.r > 0 && getMeasuredHeight() > wzfVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, wzfVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        wzf wzfVar = this.q0;
        wzfVar.n1(wzfVar.I0);
        wzfVar.o1(fArr);
    }
}
