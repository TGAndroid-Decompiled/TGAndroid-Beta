package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class me5 extends LinearLayout {
    public boolean a;
    public final ry7 b;
    public final ie5 c;
    public final je5 d;

    public me5(LaunchActivity launchActivity, ry7 ry7Var, ie5 ie5Var, je5 je5Var) {
        super(launchActivity);
        this.b = ry7Var;
        this.c = ie5Var;
        this.d = je5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ry7 ry7Var = this.b;
        ry7Var.setItemCount(5);
        ie5 ie5Var = this.c;
        ie5Var.setItemCount(5);
        je5 je5Var = this.d;
        je5Var.setItemCount(5);
        ry7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ie5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        je5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
