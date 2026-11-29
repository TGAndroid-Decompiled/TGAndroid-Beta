package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ui extends FrameLayout {
    public final ai2[] a;

    public ui(Activity activity, ai2[] ai2VarArr) {
        super(activity);
        this.a = ai2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ai2[] ai2VarArr = this.a;
        if (ai2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), ai2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
