package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class mk5 extends LinearLayout {
    public boolean a;
    public final h68 b;
    public final ik5 c;
    public final jk5 d;

    public mk5(LaunchActivity launchActivity, h68 h68Var, ik5 ik5Var, jk5 jk5Var) {
        super(launchActivity);
        this.b = h68Var;
        this.c = ik5Var;
        this.d = jk5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        h68 h68Var = this.b;
        h68Var.setItemCount(5);
        ik5 ik5Var = this.c;
        ik5Var.setItemCount(5);
        jk5 jk5Var = this.d;
        jk5Var.setItemCount(5);
        h68Var.getLayoutParams().height = cn.M(54.0f) * 5;
        ik5Var.getLayoutParams().height = cn.M(54.0f) * 5;
        jk5Var.getLayoutParams().height = cn.M(54.0f) * 5;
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
