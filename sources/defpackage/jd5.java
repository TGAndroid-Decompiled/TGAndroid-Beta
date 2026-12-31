package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class jd5 extends vf5 {
    public final md5 k0;

    public jd5(md5 md5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = md5Var;
    }

    @Override
    public final void d(vf5 vf5Var) {
        rd5 rd5Var = this.k0.Q;
        rd5 rd5Var2 = rd5.r5;
        rd5Var.w1(vf5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (pm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
