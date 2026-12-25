package defpackage;

import android.content.Context;
import android.view.View;
public final class lcd extends kdd {
    public final ycd q0;

    public lcd(ycd ycdVar, Context context) {
        super(context);
        this.q0 = ycdVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ycd ycdVar = this.q0;
        if (ycdVar.r > 0 && getMeasuredHeight() > ycdVar.r) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ycdVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), 1073741824), 0);
        }
    }

    @Override
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ycd ycdVar = this.q0;
        ycdVar.n1(ycdVar.I0);
        ycdVar.o1(fArr);
    }
}
