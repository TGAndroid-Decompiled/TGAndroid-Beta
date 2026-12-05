package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class bc5 extends LinearLayout {
    public boolean a;
    public final pw7 b;
    public final xb5 c;
    public final yb5 d;

    public bc5(LaunchActivity launchActivity, pw7 pw7Var, xb5 xb5Var, yb5 yb5Var) {
        super(launchActivity);
        this.b = pw7Var;
        this.c = xb5Var;
        this.d = yb5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        pw7 pw7Var = this.b;
        pw7Var.setItemCount(5);
        xb5 xb5Var = this.c;
        xb5Var.setItemCount(5);
        yb5 yb5Var = this.d;
        yb5Var.setItemCount(5);
        pw7Var.getLayoutParams().height = pl.M(54.0f) * 5;
        xb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
        yb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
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
