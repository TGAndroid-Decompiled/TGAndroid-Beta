package defpackage;

import android.content.Context;
import android.view.View;
public final class ov5 extends qb9 {
    public int f3;
    public final cw5 g3;

    public ov5(cw5 cw5Var, Context context) {
        super(context, null);
        this.g3 = cw5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cw5 cw5Var = this.g3;
        ov5 ov5Var = cw5Var.L1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            cw5Var.Q1 = true;
            ov5Var.setPadding(0, 0, 0, 0);
            cw5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < gl.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            cw5Var.Q1 = true;
            ov5Var.setPadding(0, i4, 0, 0);
            cw5Var.Q1 = false;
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
