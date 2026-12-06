package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class gi extends FrameLayout {
    public final byte a;
    public final ni2[] b;

    public gi(Activity activity, ni2[] ni2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ni2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ni2[] ni2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ul.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ul.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
