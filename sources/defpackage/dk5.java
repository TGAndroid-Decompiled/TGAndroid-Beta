package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class dk5 extends LinearLayout {
    public boolean a;
    public final c68 b;
    public final zj5 c;
    public final ak5 d;

    public dk5(LaunchActivity launchActivity, c68 c68Var, zj5 zj5Var, ak5 ak5Var) {
        super(launchActivity);
        this.b = c68Var;
        this.c = zj5Var;
        this.d = ak5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        c68 c68Var = this.b;
        c68Var.setItemCount(5);
        zj5 zj5Var = this.c;
        zj5Var.setItemCount(5);
        ak5 ak5Var = this.d;
        ak5Var.setItemCount(5);
        c68Var.getLayoutParams().height = an.M(54.0f) * 5;
        zj5Var.getLayoutParams().height = an.M(54.0f) * 5;
        ak5Var.getLayoutParams().height = an.M(54.0f) * 5;
        this.a = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
