package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class mi extends FrameLayout {
    public final byte a;
    public final ri2[] b;

    public mi(Activity activity, ri2[] ri2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ri2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ri2[] ri2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ri2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                if (ri2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    return;
                }
                return;
        }
    }
}
