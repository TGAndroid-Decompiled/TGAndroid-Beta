package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ek extends FrameLayout {
    public final ai2[] a;

    public ek(Context context, ai2[] ai2VarArr) {
        super(context);
        this.a = ai2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ai2[] ai2VarArr = this.a;
        if (ai2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, hm.L(7.0f) + ai2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
