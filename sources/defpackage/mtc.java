package defpackage;

import android.content.Context;
import android.view.View;
public final class mtc extends kuc {
    public final ytc m0;

    public mtc(ytc ytcVar, Context context) {
        super(context);
        this.m0 = ytcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ytc ytcVar = this.m0;
        if (ytcVar.r > 0 && getMeasuredHeight() > ytcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ytcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ytc ytcVar = this.m0;
        ytcVar.Y0(ytcVar.A0);
        ytcVar.Z0(fArr);
    }
}
