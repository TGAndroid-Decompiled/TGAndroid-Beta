package defpackage;

import android.content.Context;
import android.view.View;
public final class e46 extends bn9 {
    public int j3;
    public final r46 k3;

    public e46(r46 r46Var, Context context) {
        super(context, null);
        this.k3 = r46Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        r46 r46Var = this.k3;
        e46 e46Var = r46Var.O1;
        if (this.j3 != View.MeasureSpec.getSize(i2)) {
            this.j3 = View.MeasureSpec.getSize(i2);
            r46Var.T1 = true;
            e46Var.setPadding(0, 0, 0, 0);
            r46Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.j3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < cm.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.j3 - measuredHeight;
            }
            r46Var.T1 = true;
            e46Var.setPadding(0, i4, 0, 0);
            r46Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.k3.T1) {
            return;
        }
        super.requestLayout();
    }
}
