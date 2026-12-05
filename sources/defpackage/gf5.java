package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class gf5 extends FrameLayout {
    public final jc5 a;

    public gf5(jc5 jc5Var, Context context) {
        super(context);
        this.a = jc5Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        jc5 jc5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jc5Var.i1.getLayoutParams();
        if (z) {
            int M = pl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = pl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = xq8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        jc5Var.h1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(370.0f), 1073741824));
        measureChildWithMargins(jc5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(pl.M(64.0f), 1073741824), 0);
    }
}
