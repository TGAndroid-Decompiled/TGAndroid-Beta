package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ql5 extends mo5 {
    public final tl5 k0;

    public ql5(tl5 tl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = tl5Var;
    }

    @Override
    public final void d(mo5 mo5Var) {
        yl5 yl5Var = this.k0.Q;
        yl5 yl5Var2 = yl5.r5;
        yl5Var.w1(mo5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (cn.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
