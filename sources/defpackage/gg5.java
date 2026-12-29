package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class gg5 extends ui5 {
    public final jg5 k0;

    public gg5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = jg5Var;
    }

    @Override
    public final void d(ui5 ui5Var) {
        og5 og5Var = this.k0.Q;
        og5 og5Var2 = og5.r5;
        og5Var.w1(ui5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (nm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
