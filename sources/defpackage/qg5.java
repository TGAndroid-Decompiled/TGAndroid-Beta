package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class qg5 extends FrameLayout {
    public final ud5 a;

    public qg5(ud5 ud5Var, Context context) {
        super(context);
        this.a = ud5Var;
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
        ud5 ud5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ud5Var.i1.getLayoutParams();
        if (z) {
            int M = am.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = am.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = zr8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        ud5Var.h1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(370.0f), 1073741824));
        measureChildWithMargins(ud5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(am.M(64.0f), 1073741824), 0);
    }
}
