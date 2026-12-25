package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class mn5 extends FrameLayout {
    public final rk5 a;

    public mn5(rk5 rk5Var, Context context) {
        super(context);
        this.a = rk5Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        rk5 rk5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rk5Var.l1.getLayoutParams();
        if (z) {
            int M = cn.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cn.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = k09.E(200.0f, View.MeasureSpec.getSize(i), 2);
        rk5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(370.0f), 1073741824));
        measureChildWithMargins(rk5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), 1073741824), 0);
    }
}
