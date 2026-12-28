package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class fj extends FrameLayout {
    public final byte a;
    public final ni2[] b;

    public fj(Context context, ni2[] ni2VarArr, byte b) {
        super(context);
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
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 1:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 2:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            case 3:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (ni2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), nm.M(7.0f) + ni2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
