package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class bc5 extends FrameLayout {
    public final e95 a;

    public bc5(e95 e95Var, Context context) {
        super(context);
        this.a = e95Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        e95 e95Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) e95Var.m1.getLayoutParams();
        if (z) {
            int M = gl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = gl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = km8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        e95Var.l1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(370.0f), 1073741824));
        measureChildWithMargins(e95Var.n1, 0, 0, View.MeasureSpec.makeMeasureSpec(gl.M(64.0f), 1073741824), 0);
    }
}
