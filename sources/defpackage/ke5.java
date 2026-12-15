package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class ke5 extends LinearLayout {
    public boolean a;
    public final py7 b;
    public final ge5 c;
    public final he5 d;

    public ke5(LaunchActivity launchActivity, py7 py7Var, ge5 ge5Var, he5 he5Var) {
        super(launchActivity);
        this.b = py7Var;
        this.c = ge5Var;
        this.d = he5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        py7 py7Var = this.b;
        py7Var.setItemCount(5);
        ge5 ge5Var = this.c;
        ge5Var.setItemCount(5);
        he5 he5Var = this.d;
        he5Var.setItemCount(5);
        py7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        ge5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        he5Var.getLayoutParams().height = bm.M(54.0f) * 5;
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
