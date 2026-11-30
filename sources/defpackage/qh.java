package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class qh extends FrameLayout {
    public final ch2[] a;

    public qh(Activity activity, ch2[] ch2VarArr) {
        super(activity);
        this.a = ch2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ch2[] ch2VarArr = this.a;
        if (ch2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, hl.M(7.0f) + ch2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
