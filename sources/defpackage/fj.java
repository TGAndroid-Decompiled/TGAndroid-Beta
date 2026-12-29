package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class fj extends FrameLayout {
    public final byte a;
    public final oi2[] b;

    public fj(Context context, oi2[] oi2VarArr, byte b) {
        super(context);
        this.a = b;
        this.b = oi2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        oi2[] oi2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 1:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 2:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 3:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (oi2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + oi2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
