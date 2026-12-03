package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ci extends FrameLayout {
    public final ji2[] a;

    public ci(Activity activity, ji2[] ji2VarArr) {
        super(activity);
        this.a = ji2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ji2[] ji2VarArr = this.a;
        if (ji2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), ji2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
