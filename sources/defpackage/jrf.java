package defpackage;

import android.content.Context;
import android.view.View;
public final class jrf extends isf {
    public final wrf q0;

    public jrf(wrf wrfVar, Context context) {
        super(context);
        this.q0 = wrfVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        wrf wrfVar = this.q0;
        if (wrfVar.r > 0 && getMeasuredHeight() > wrfVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, wrfVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        wrf wrfVar = this.q0;
        wrfVar.n1(wrfVar.I0);
        wrfVar.o1(fArr);
    }
}
