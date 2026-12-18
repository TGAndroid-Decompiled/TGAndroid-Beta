package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class jm5 extends FrameLayout {
    public final nj5 a;

    public jm5(nj5 nj5Var, Context context) {
        super(context);
        this.a = nj5Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.x0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        nj5 nj5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nj5Var.l1.getLayoutParams();
        if (z) {
            int M = cm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = wz8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        nj5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(370.0f), 1073741824));
        measureChildWithMargins(nj5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), 1073741824), 0);
    }
}
