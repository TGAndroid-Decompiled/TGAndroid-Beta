package defpackage;

import android.content.Context;
import android.view.View;
public final class gw5 extends rb9 {
    public final byte i3;
    public int j3;
    public final Object k3;

    public gw5(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.k3 = obj;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a4b a4bVar;
        byte b = this.i3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                qw5 qw5Var = (qw5) obj;
                gw5 gw5Var = qw5Var.O1;
                if (this.j3 != View.MeasureSpec.getSize(i2)) {
                    this.j3 = View.MeasureSpec.getSize(i2);
                    qw5Var.T1 = true;
                    gw5Var.setPadding(0, 0, 0, 0);
                    qw5Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                    int measuredHeight = getMeasuredHeight();
                    int i3 = this.j3;
                    int i4 = (int) ((i3 / 5.0f) * 2.0f);
                    if (i4 < pm.M(60.0f) + (i3 - measuredHeight)) {
                        i4 = this.j3 - measuredHeight;
                    }
                    qw5Var.T1 = true;
                    gw5Var.setPadding(0, i4, 0, 0);
                    qw5Var.T1 = false;
                    measure(i, View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                if (this.j3 != getMeasuredHeight() && (a4bVar = ((t4b) obj).a0) != null) {
                    a4bVar.f();
                }
                this.j3 = getMeasuredHeight();
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!((qw5) this.k3).T1) {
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
