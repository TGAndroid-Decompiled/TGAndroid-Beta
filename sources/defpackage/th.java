package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class th extends FrameLayout {
    public final vh2[] a;

    public th(Activity activity, vh2[] vh2VarArr) {
        super(activity);
        this.a = vh2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vh2[] vh2VarArr = this.a;
        if (vh2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
