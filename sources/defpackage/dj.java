package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class dj extends FrameLayout {
    public final vh2[] a;

    public dj(Context context, vh2[] vh2VarArr) {
        super(context);
        this.a = vh2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vh2[] vh2VarArr = this.a;
        if (vh2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, gl.M(7.0f) + vh2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
