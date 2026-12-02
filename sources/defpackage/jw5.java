package defpackage;

import android.content.Context;
import android.view.View;
public final class jw5 extends mc9 {
    public int f3;
    public final xw5 g3;

    public jw5(xw5 xw5Var, Context context) {
        super(context, null);
        this.g3 = xw5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xw5 xw5Var = this.g3;
        jw5 jw5Var = xw5Var.L1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            xw5Var.Q1 = true;
            jw5Var.setPadding(0, 0, 0, 0);
            xw5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < ol.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            xw5Var.Q1 = true;
            jw5Var.setPadding(0, i4, 0, 0);
            xw5Var.Q1 = false;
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
