package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class he5 extends LinearLayout {
    public boolean a;
    public final ly7 b;
    public final de5 c;
    public final ee5 d;

    public he5(LaunchActivity launchActivity, ly7 ly7Var, de5 de5Var, ee5 ee5Var) {
        super(launchActivity);
        this.b = ly7Var;
        this.c = de5Var;
        this.d = ee5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ly7 ly7Var = this.b;
        ly7Var.setItemCount(5);
        de5 de5Var = this.c;
        de5Var.setItemCount(5);
        ee5 ee5Var = this.d;
        ee5Var.setItemCount(5);
        ly7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        de5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ee5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
