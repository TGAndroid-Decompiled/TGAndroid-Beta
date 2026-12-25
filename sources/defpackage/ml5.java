package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ml5 extends io5 {
    public final pl5 k0;

    public ml5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = pl5Var;
    }

    @Override
    public final void d(io5 io5Var) {
        ul5 ul5Var = this.k0.Q;
        ul5 ul5Var2 = ul5.r5;
        ul5Var.w1(io5Var);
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
