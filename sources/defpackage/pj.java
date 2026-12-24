package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pj extends FrameLayout {
    public final jl2[] a;

    public pj(Activity activity, jl2[] jl2VarArr) {
        super(activity);
        this.a = jl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jl2[] jl2VarArr = this.a;
        if (jl2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), jl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
