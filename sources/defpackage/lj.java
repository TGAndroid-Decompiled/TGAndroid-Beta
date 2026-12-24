package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class lj extends FrameLayout {
    public final jl2[] a;

    public lj(Activity activity, jl2[] jl2VarArr) {
        super(activity);
        this.a = jl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jl2[] jl2VarArr = this.a;
        if (jl2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, cn.M(7.0f) + jl2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
