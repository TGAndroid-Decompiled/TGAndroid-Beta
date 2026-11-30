package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class th extends FrameLayout {
    public final bh2[] a;

    public th(Activity activity, bh2[] bh2VarArr) {
        super(activity);
        this.a = bh2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bh2[] bh2VarArr = this.a;
        if (bh2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
