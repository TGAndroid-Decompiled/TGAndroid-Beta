package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class ni extends FrameLayout {
    public final byte a;
    public final gk2[] b;

    public ni(Activity activity, gk2[] gk2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = gk2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        gk2[] gk2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (gk2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cm.M(7.0f) + gk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (gk2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cm.M(7.0f) + gk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
