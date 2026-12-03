package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class rb5 extends LinearLayout {
    public boolean a;
    public final ev7 b;
    public final nb5 c;
    public final ob5 d;

    public rb5(LaunchActivity launchActivity, ev7 ev7Var, nb5 nb5Var, ob5 ob5Var) {
        super(launchActivity);
        this.b = ev7Var;
        this.c = nb5Var;
        this.d = ob5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ev7 ev7Var = this.b;
        ev7Var.setItemCount(5);
        nb5 nb5Var = this.c;
        nb5Var.setItemCount(5);
        ob5 ob5Var = this.d;
        ob5Var.setItemCount(5);
        ev7Var.getLayoutParams().height = ol.M(54.0f) * 5;
        nb5Var.getLayoutParams().height = ol.M(54.0f) * 5;
        ob5Var.getLayoutParams().height = ol.M(54.0f) * 5;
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
