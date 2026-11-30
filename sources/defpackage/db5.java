package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class db5 extends be5 {
    public final gb5 h0;

    public db5(gb5 gb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = gb5Var;
    }

    @Override
    public final void d(be5 be5Var) {
        lb5 lb5Var = this.h0.N;
        lb5 lb5Var2 = lb5.s5;
        lb5Var.B1(be5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (hl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
