package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class tb5 extends LinearLayout {
    public boolean a;
    public final fv7 b;
    public final pb5 c;
    public final qb5 d;

    public tb5(LaunchActivity launchActivity, fv7 fv7Var, pb5 pb5Var, qb5 qb5Var) {
        super(launchActivity);
        this.b = fv7Var;
        this.c = pb5Var;
        this.d = qb5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        fv7 fv7Var = this.b;
        fv7Var.setItemCount(5);
        pb5 pb5Var = this.c;
        pb5Var.setItemCount(5);
        qb5 qb5Var = this.d;
        qb5Var.setItemCount(5);
        fv7Var.getLayoutParams().height = pl.M(54.0f) * 5;
        pb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
        qb5Var.getLayoutParams().height = pl.M(54.0f) * 5;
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
