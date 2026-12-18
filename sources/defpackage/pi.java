package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class pi extends FrameLayout {
    public final gk2[] a;

    public pi(Activity activity, gk2[] gk2VarArr) {
        super(activity);
        this.a = gk2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gk2[] gk2VarArr = this.a;
        if (gk2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), gk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
