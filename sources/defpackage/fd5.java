package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class fd5 extends FrameLayout {
    public final ia5 a;

    public fd5(ia5 ia5Var, Context context) {
        super(context);
        this.a = ia5Var;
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
        ia5 ia5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ia5Var.m1.getLayoutParams();
        if (z) {
            int M = hl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = hl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = tn8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        ia5Var.l1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(370.0f), 1073741824));
        measureChildWithMargins(ia5Var.n1, 0, 0, View.MeasureSpec.makeMeasureSpec(hl.M(64.0f), 1073741824), 0);
    }
}
