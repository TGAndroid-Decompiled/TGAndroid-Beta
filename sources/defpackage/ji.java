package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ji extends FrameLayout {
    public final ri2[] a;

    public ji(Activity activity, ri2[] ri2VarArr) {
        super(activity);
        this.a = ri2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ri2[] ri2VarArr = this.a;
        if (ri2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, am.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
