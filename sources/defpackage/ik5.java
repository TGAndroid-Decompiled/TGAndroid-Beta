package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class ik5 extends LinearLayout {
    public boolean a;
    public final t58 b;
    public final ek5 c;
    public final fk5 d;

    public ik5(LaunchActivity launchActivity, t58 t58Var, ek5 ek5Var, fk5 fk5Var) {
        super(launchActivity);
        this.b = t58Var;
        this.c = ek5Var;
        this.d = fk5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        t58 t58Var = this.b;
        t58Var.setItemCount(5);
        ek5 ek5Var = this.c;
        ek5Var.setItemCount(5);
        fk5 fk5Var = this.d;
        fk5Var.setItemCount(5);
        t58Var.getLayoutParams().height = cn.M(54.0f) * 5;
        ek5Var.getLayoutParams().height = cn.M(54.0f) * 5;
        fk5Var.getLayoutParams().height = cn.M(54.0f) * 5;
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
