package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class mj extends FrameLayout {
    public final ii2[] a;

    public mj(Context context, ii2[] ii2VarArr) {
        super(context);
        this.a = ii2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ii2[] ii2VarArr = this.a;
        if (ii2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, pl.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
