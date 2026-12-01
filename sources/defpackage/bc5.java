package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class bc5 extends af5 {
    public final ec5 h0;

    public bc5(ec5 ec5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ec5Var;
    }

    @Override
    public final void d(af5 af5Var) {
        jc5 jc5Var = this.h0.N;
        jc5 jc5Var2 = jc5.o5;
        jc5Var.v1(af5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (gl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
