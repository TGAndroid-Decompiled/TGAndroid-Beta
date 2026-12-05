package defpackage;

import android.content.Context;
import android.view.View;
public final class dyc extends czc {
    public final pyc m0;

    public dyc(pyc pycVar, Context context) {
        super(context);
        this.m0 = pycVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        pyc pycVar = this.m0;
        if (pycVar.r > 0 && getMeasuredHeight() > pycVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, pycVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        pyc pycVar = this.m0;
        pycVar.c1(pycVar.F0);
        pycVar.d1(fArr);
    }
}
