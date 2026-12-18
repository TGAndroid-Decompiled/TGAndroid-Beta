package defpackage;

import android.content.Context;
import android.view.View;
public final class jbd extends hcd {
    public final vbd q0;

    public jbd(vbd vbdVar, Context context) {
        super(context);
        this.q0 = vbdVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        vbd vbdVar = this.q0;
        if (vbdVar.r > 0 && getMeasuredHeight() > vbdVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, vbdVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        vbd vbdVar = this.q0;
        vbdVar.k1(vbdVar.I0);
        vbdVar.l1(fArr);
    }
}
