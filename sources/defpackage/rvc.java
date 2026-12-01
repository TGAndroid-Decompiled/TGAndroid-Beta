package defpackage;

import android.content.Context;
import android.view.View;
public final class rvc extends pwc {
    public final dwc m0;

    public rvc(dwc dwcVar, Context context) {
        super(context);
        this.m0 = dwcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        dwc dwcVar = this.m0;
        if (dwcVar.r > 0 && getMeasuredHeight() > dwcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, dwcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        dwc dwcVar = this.m0;
        dwcVar.c1(dwcVar.F0);
        dwcVar.d1(fArr);
    }
}
