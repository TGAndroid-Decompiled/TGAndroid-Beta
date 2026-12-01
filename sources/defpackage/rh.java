package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class rh extends FrameLayout {
    public final byte a;
    public final vh2[] b;

    public rh(Activity activity, vh2[] vh2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = vh2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        vh2[] vh2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (vh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), gl.M(7.0f) + vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (vh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), gl.M(7.0f) + vh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
