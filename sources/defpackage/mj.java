package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class mj extends FrameLayout {
    public final byte a;
    public final al2[] b;

    public mj(Activity activity, al2[] al2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = al2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        al2[] al2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (al2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + al2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (al2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + al2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
