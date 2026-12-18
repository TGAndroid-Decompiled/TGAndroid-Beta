package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class jk5 extends fn5 {
    public final mk5 k0;

    public jk5(mk5 mk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = mk5Var;
    }

    @Override
    public final void d(fn5 fn5Var) {
        rk5 rk5Var = this.k0.Q;
        rk5 rk5Var2 = rk5.r5;
        rk5Var.v1(fn5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (cm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
