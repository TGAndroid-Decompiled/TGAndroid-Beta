package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class aa5 extends LinearLayout {
    public boolean a;
    public final kt7 b;
    public final w95 c;
    public final x95 d;

    public aa5(LaunchActivity launchActivity, kt7 kt7Var, w95 w95Var, x95 x95Var) {
        super(launchActivity);
        this.b = kt7Var;
        this.c = w95Var;
        this.d = x95Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        kt7 kt7Var = this.b;
        kt7Var.setItemCount(5);
        w95 w95Var = this.c;
        w95Var.setItemCount(5);
        x95 x95Var = this.d;
        x95Var.setItemCount(5);
        kt7Var.getLayoutParams().height = hl.M(54.0f) * 5;
        w95Var.getLayoutParams().height = hl.M(54.0f) * 5;
        x95Var.getLayoutParams().height = hl.M(54.0f) * 5;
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
