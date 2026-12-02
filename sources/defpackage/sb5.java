package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class sb5 extends LinearLayout {
    public boolean a;
    public final fv7 b;
    public final ob5 c;
    public final pb5 d;

    public sb5(LaunchActivity launchActivity, fv7 fv7Var, ob5 ob5Var, pb5 pb5Var) {
        super(launchActivity);
        this.b = fv7Var;
        this.c = ob5Var;
        this.d = pb5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        fv7 fv7Var = this.b;
        fv7Var.setItemCount(5);
        ob5 ob5Var = this.c;
        ob5Var.setItemCount(5);
        pb5 pb5Var = this.d;
        pb5Var.setItemCount(5);
        fv7Var.getLayoutParams().height = ol.M(54.0f) * 5;
        ob5Var.getLayoutParams().height = ol.M(54.0f) * 5;
        pb5Var.getLayoutParams().height = ol.M(54.0f) * 5;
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
