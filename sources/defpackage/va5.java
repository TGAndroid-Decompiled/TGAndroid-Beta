package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class va5 extends td5 {
    public final ya5 h0;

    public va5(ya5 ya5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ya5Var;
    }

    @Override
    public final void d(td5 td5Var) {
        db5 db5Var = this.h0.N;
        db5 db5Var2 = db5.s5;
        db5Var.B1(td5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (hm.O1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
