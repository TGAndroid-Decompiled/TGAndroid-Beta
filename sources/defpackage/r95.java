package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class r95 extends LinearLayout {
    public boolean a;
    public final ns7 b;
    public final n95 c;
    public final o95 d;

    public r95(LaunchActivity launchActivity, ns7 ns7Var, n95 n95Var, o95 o95Var) {
        super(launchActivity);
        this.b = ns7Var;
        this.c = n95Var;
        this.d = o95Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ns7 ns7Var = this.b;
        ns7Var.setItemCount(5);
        n95 n95Var = this.c;
        n95Var.setItemCount(5);
        o95 o95Var = this.d;
        o95Var.setItemCount(5);
        ns7Var.getLayoutParams().height = hm.L(54.0f) * 5;
        n95Var.getLayoutParams().height = hm.L(54.0f) * 5;
        o95Var.getLayoutParams().height = hm.L(54.0f) * 5;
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
