package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class hc5 extends LinearLayout {
    public boolean a;
    public final ww7 b;
    public final dc5 c;
    public final ec5 d;

    public hc5(LaunchActivity launchActivity, ww7 ww7Var, dc5 dc5Var, ec5 ec5Var) {
        super(launchActivity);
        this.b = ww7Var;
        this.c = dc5Var;
        this.d = ec5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ww7 ww7Var = this.b;
        ww7Var.setItemCount(5);
        dc5 dc5Var = this.c;
        dc5Var.setItemCount(5);
        ec5 ec5Var = this.d;
        ec5Var.setItemCount(5);
        ww7Var.getLayoutParams().height = ul.M(54.0f) * 5;
        dc5Var.getLayoutParams().height = ul.M(54.0f) * 5;
        ec5Var.getLayoutParams().height = ul.M(54.0f) * 5;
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
