package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class hl5 extends do5 {
    public final kl5 k0;

    public hl5(kl5 kl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = kl5Var;
    }

    @Override
    public final void d(do5 do5Var) {
        pl5 pl5Var = this.k0.Q;
        pl5 pl5Var2 = pl5.r5;
        pl5Var.w1(do5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (an.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
