package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class dj extends FrameLayout {
    public final bh2[] a;

    public dj(Context context, bh2[] bh2VarArr) {
        super(context);
        this.a = bh2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bh2[] bh2VarArr = this.a;
        if (bh2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, gl.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
