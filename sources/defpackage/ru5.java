package defpackage;

import android.content.Context;
import android.view.View;
public final class ru5 extends ra9 {
    public int f3;
    public final ev5 g3;

    public ru5(ev5 ev5Var, Context context) {
        super(context, null);
        this.g3 = ev5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ev5 ev5Var = this.g3;
        ru5 ru5Var = ev5Var.P1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            ev5Var.U1 = true;
            ru5Var.setPadding(0, 0, 0, 0);
            ev5Var.U1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < hl.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            ev5Var.U1 = true;
            ru5Var.setPadding(0, i4, 0, 0);
            ev5Var.U1 = false;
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
