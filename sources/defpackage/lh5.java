package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class lh5 extends FrameLayout {
    public final pe5 a;

    public lh5(pe5 pe5Var, Context context) {
        super(context);
        this.a = pe5Var;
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
        pe5 pe5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pe5Var.i1.getLayoutParams();
        if (z) {
            int M = bm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = bm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = zs8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        pe5Var.h1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(370.0f), 1073741824));
        measureChildWithMargins(pe5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(bm.M(64.0f), 1073741824), 0);
    }
}
