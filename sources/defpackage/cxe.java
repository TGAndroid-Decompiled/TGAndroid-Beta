package defpackage;

import android.content.Context;
import android.view.View;
public final class cxe extends cye {
    public final pxe q0;

    public cxe(pxe pxeVar, Context context) {
        super(context);
        this.q0 = pxeVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        pxe pxeVar = this.q0;
        if (pxeVar.r > 0 && getMeasuredHeight() > pxeVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, pxeVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        pxe pxeVar = this.q0;
        pxeVar.n1(pxeVar.I0);
        pxeVar.o1(fArr);
    }
}
