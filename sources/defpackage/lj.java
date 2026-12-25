package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class lj extends FrameLayout {
    public final hl2[] a;

    public lj(Activity activity, hl2[] hl2VarArr) {
        super(activity);
        this.a = hl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hl2[] hl2VarArr = this.a;
        if (hl2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
