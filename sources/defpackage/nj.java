package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class nj extends FrameLayout {
    public final byte a;
    public final hl2[] b;

    public nj(Activity activity, hl2[] hl2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = hl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        hl2[] hl2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (hl2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (hl2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
