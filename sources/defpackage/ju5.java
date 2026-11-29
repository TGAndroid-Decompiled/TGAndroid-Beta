package defpackage;

import android.content.Context;
import android.view.View;
public final class ju5 extends u99 {
    public int f3;
    public final wu5 g3;

    public ju5(wu5 wu5Var, Context context) {
        super(context, null);
        this.g3 = wu5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wu5 wu5Var = this.g3;
        ju5 ju5Var = wu5Var.P1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            wu5Var.U1 = true;
            ju5Var.setPadding(0, 0, 0, 0);
            wu5Var.U1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < hm.L(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            wu5Var.U1 = true;
            ju5Var.setPadding(0, i4, 0, 0);
            wu5Var.U1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.g3.U1) {
            return;
        }
        super.requestLayout();
    }
}
