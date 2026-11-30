package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class sh extends FrameLayout {
    public final byte a;
    public final ch2[] b;

    public sh(Activity activity, ch2[] ch2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ch2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ch2[] ch2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ch2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hl.M(7.0f) + ch2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (ch2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hl.M(7.0f) + ch2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
