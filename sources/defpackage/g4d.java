package defpackage;

import android.content.Context;
import android.view.View;
public final class g4d extends f5d {
    public final s4d n0;

    public g4d(s4d s4dVar, Context context) {
        super(context);
        this.n0 = s4dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        s4d s4dVar = this.n0;
        if (s4dVar.r > 0 && getMeasuredHeight() > s4dVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, s4dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        s4d s4dVar = this.n0;
        s4dVar.d1(s4dVar.F0);
        s4dVar.e1(fArr);
    }
}
