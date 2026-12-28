package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class eg5 extends si5 {
    public final hg5 k0;

    public eg5(hg5 hg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = hg5Var;
    }

    @Override
    public final void d(si5 si5Var) {
        mg5 mg5Var = this.k0.Q;
        mg5 mg5Var2 = mg5.r5;
        mg5Var.w1(si5Var);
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
