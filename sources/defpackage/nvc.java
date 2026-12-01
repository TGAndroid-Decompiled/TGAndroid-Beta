package defpackage;

import android.content.Context;
import android.view.View;
public final class nvc extends lwc {
    public final zvc m0;

    public nvc(zvc zvcVar, Context context) {
        super(context);
        this.m0 = zvcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        zvc zvcVar = this.m0;
        if (zvcVar.r > 0 && getMeasuredHeight() > zvcVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, zvcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        zvc zvcVar = this.m0;
        zvcVar.b1(zvcVar.F0);
        zvcVar.c1(fArr);
    }
}
