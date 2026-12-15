package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class oi extends FrameLayout {
    public final dj2[] a;

    public oi(Activity activity, dj2[] dj2VarArr) {
        super(activity);
        this.a = dj2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dj2[] dj2VarArr = this.a;
        if (dj2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), dj2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
