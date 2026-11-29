package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class si extends FrameLayout {
    public final byte a;
    public final ai2[] b;

    public si(Activity activity, ai2[] ai2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ai2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ai2[] ai2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ai2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hm.L(7.0f) + ai2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (ai2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hm.L(7.0f) + ai2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
