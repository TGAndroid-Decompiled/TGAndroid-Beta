package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class hj extends FrameLayout {
    public final byte a;
    public final bh2[] b;

    public hj(Context context, bh2[] bh2VarArr, byte b) {
        super(context);
        this.a = b;
        this.b = bh2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        bh2[] bh2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 1:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 2:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 3:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (bh2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pm.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
