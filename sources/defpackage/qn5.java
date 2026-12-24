package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class qn5 extends FrameLayout {
    public final vk5 a;

    public qn5(vk5 vk5Var, Context context) {
        super(context);
        this.a = vk5Var;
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
        vk5 vk5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vk5Var.l1.getLayoutParams();
        if (z) {
            int M = cn.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cn.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = j19.E(200.0f, View.MeasureSpec.getSize(i), 2);
        vk5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(370.0f), 1073741824));
        measureChildWithMargins(vk5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), 1073741824), 0);
    }
}
