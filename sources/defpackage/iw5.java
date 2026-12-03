package defpackage;

import android.content.Context;
import android.view.View;
public final class iw5 extends lc9 {
    public int f3;
    public final ww5 g3;

    public iw5(ww5 ww5Var, Context context) {
        super(context, null);
        this.g3 = ww5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ww5 ww5Var = this.g3;
        iw5 iw5Var = ww5Var.L1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            ww5Var.Q1 = true;
            iw5Var.setPadding(0, 0, 0, 0);
            ww5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < ol.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            ww5Var.Q1 = true;
            iw5Var.setPadding(0, i4, 0, 0);
            ww5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.g3.Q1) {
            return;
        }
        super.requestLayout();
    }
}
