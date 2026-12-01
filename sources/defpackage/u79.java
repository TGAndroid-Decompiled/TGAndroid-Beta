package defpackage;

import android.content.Context;
import android.view.View;
public final class u79 extends qb9 {
    public final c89 f3;

    public u79(c89 c89Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.f3 = c89Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        c89 c89Var = this.f3;
        u67 u67Var = c89Var.K;
        if (u67Var != null) {
            u67Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        c89Var.f();
    }
}
