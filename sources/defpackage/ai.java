package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ai extends FrameLayout {
    public final byte a;
    public final ii2[] b;

    public ai(Activity activity, ii2[] ii2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ii2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ii2[] ii2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ii2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (ii2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
