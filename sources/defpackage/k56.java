package defpackage;

import android.content.Context;
import android.view.View;
public final class k56 extends un9 {
    public int i3;
    public final x56 j3;

    public k56(x56 x56Var, Context context) {
        super(context, null);
        this.j3 = x56Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        x56 x56Var = this.j3;
        k56 k56Var = x56Var.O1;
        if (this.i3 != View.MeasureSpec.getSize(i2)) {
            this.i3 = View.MeasureSpec.getSize(i2);
            x56Var.T1 = true;
            k56Var.setPadding(0, 0, 0, 0);
            x56Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.i3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < cn.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.i3 - measuredHeight;
            }
            x56Var.T1 = true;
            k56Var.setPadding(0, i4, 0, 0);
            x56Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.j3.T1) {
            return;
        }
        super.requestLayout();
    }
}
