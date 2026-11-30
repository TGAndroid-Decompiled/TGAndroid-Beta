package defpackage;

import android.content.Context;
import android.view.View;
public final class o59 extends l99 {
    public final w59 f3;

    public o59(w59 w59Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.f3 = w59Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        w59 w59Var = this.f3;
        u47 u47Var = w59Var.K;
        if (u47Var != null) {
            u47Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        w59Var.f();
    }
}
