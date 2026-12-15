package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class je5 extends LinearLayout {
    public boolean a;
    public final oy7 b;
    public final fe5 c;
    public final ge5 d;

    public je5(LaunchActivity launchActivity, oy7 oy7Var, fe5 fe5Var, ge5 ge5Var) {
        super(launchActivity);
        this.b = oy7Var;
        this.c = fe5Var;
        this.d = ge5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        oy7 oy7Var = this.b;
        oy7Var.setItemCount(5);
        fe5 fe5Var = this.c;
        fe5Var.setItemCount(5);
        ge5 ge5Var = this.d;
        ge5Var.setItemCount(5);
        oy7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        fe5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ge5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
