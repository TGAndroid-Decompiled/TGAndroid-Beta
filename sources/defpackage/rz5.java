package defpackage;

import android.content.Context;
import android.view.View;
public final class rz5 extends ch9 {
    public final byte i3;
    public int j3;
    public final Object k3;

    public rz5(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.k3 = obj;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yab yabVar;
        byte b = this.i3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                c06 c06Var = (c06) obj;
                rz5 rz5Var = c06Var.O1;
                if (this.j3 != View.MeasureSpec.getSize(i2)) {
                    this.j3 = View.MeasureSpec.getSize(i2);
                    c06Var.T1 = true;
                    rz5Var.setPadding(0, 0, 0, 0);
                    c06Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                    int measuredHeight = getMeasuredHeight();
                    int i3 = this.j3;
                    int i4 = (int) ((i3 / 5.0f) * 2.0f);
                    if (i4 < nm.M(60.0f) + (i3 - measuredHeight)) {
                        i4 = this.j3 - measuredHeight;
                    }
                    c06Var.T1 = true;
                    rz5Var.setPadding(0, i4, 0, 0);
                    c06Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                if (this.j3 != getMeasuredHeight() && (yabVar = ((sbb) obj).a0) != null) {
                    yabVar.f();
                }
                this.j3 = getMeasuredHeight();
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!((c06) this.k3).T1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }
}
