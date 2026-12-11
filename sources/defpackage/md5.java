package defpackage;

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;
public final class md5 extends LinearLayout {
    public boolean a;
    public final ox7 b;
    public final id5 c;
    public final jd5 d;

    public md5(LaunchActivity launchActivity, ox7 ox7Var, id5 id5Var, jd5 jd5Var) {
        super(launchActivity);
        this.b = ox7Var;
        this.c = id5Var;
        this.d = jd5Var;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ox7 ox7Var = this.b;
        ox7Var.setItemCount(5);
        id5 id5Var = this.c;
        id5Var.setItemCount(5);
        jd5 jd5Var = this.d;
        jd5Var.setItemCount(5);
        ox7Var.getLayoutParams().height = am.M(54.0f) * 5;
        id5Var.getLayoutParams().height = am.M(54.0f) * 5;
        jd5Var.getLayoutParams().height = am.M(54.0f) * 5;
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
