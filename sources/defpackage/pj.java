package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pj extends FrameLayout {
    public final hl2[] a;

    public pj(Activity activity, hl2[] hl2VarArr) {
        super(activity);
        this.a = hl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hl2[] hl2VarArr = this.a;
        if (hl2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
