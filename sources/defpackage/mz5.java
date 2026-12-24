package defpackage;

import android.content.Context;
import android.view.View;
public final class mz5 extends bi9 {
    public int f3;
    public final a06 g3;

    public mz5(a06 a06Var, Context context) {
        super(context, null);
        this.g3 = a06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a06 a06Var = this.g3;
        mz5 mz5Var = a06Var.L1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            a06Var.Q1 = true;
            mz5Var.setPadding(0, 0, 0, 0);
            a06Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < bm.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            a06Var.Q1 = true;
            mz5Var.setPadding(0, i4, 0, 0);
            a06Var.Q1 = false;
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
