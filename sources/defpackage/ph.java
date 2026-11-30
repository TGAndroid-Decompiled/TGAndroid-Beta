package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ph extends FrameLayout {
    public final bh2[] a;

    public ph(Activity activity, bh2[] bh2VarArr) {
        super(activity);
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
