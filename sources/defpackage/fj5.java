package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class fj5 extends LinearLayout {
    public boolean a;
    public final s48 b;
    public final bj5 c;
    public final cj5 d;

    public fj5(LaunchActivity launchActivity, s48 s48Var, bj5 bj5Var, cj5 cj5Var) {
        super(launchActivity);
        this.b = s48Var;
        this.c = bj5Var;
        this.d = cj5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        s48 s48Var = this.b;
        s48Var.setItemCount(5);
        bj5 bj5Var = this.c;
        bj5Var.setItemCount(5);
        cj5 cj5Var = this.d;
        cj5Var.setItemCount(5);
        s48Var.getLayoutParams().height = cm.M(54.0f) * 5;
        bj5Var.getLayoutParams().height = cm.M(54.0f) * 5;
        cj5Var.getLayoutParams().height = cm.M(54.0f) * 5;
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
