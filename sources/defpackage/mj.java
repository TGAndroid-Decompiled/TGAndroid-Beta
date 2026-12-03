package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class mj extends FrameLayout {
    public final ji2[] a;

    public mj(Context context, ji2[] ji2VarArr) {
        super(context);
        this.a = ji2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ji2[] ji2VarArr = this.a;
        if (ji2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, pl.M(7.0f) + ji2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
