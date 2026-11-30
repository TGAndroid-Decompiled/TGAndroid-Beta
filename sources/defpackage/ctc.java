package defpackage;

import android.content.Context;
import android.view.View;
public final class ctc extends auc {
    public final otc m0;

    public ctc(otc otcVar, Context context) {
        super(context);
        this.m0 = otcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        otc otcVar = this.m0;
        if (otcVar.r > 0 && getMeasuredHeight() > otcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, otcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        otc otcVar = this.m0;
        otcVar.X0(otcVar.A0);
        otcVar.Y0(fArr);
    }
}
