package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class sj extends FrameLayout {
    public final ni2[] a;

    public sj(Context context, ni2[] ni2VarArr) {
        super(context);
        this.a = ni2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ni2[] ni2VarArr = this.a;
        if (ni2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, ul.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
