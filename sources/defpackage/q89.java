package defpackage;

import android.content.Context;
import android.view.View;
public final class q89 extends mc9 {
    public final y89 f3;

    public q89(y89 y89Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.f3 = y89Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        y89 y89Var = this.f3;
        o77 o77Var = y89Var.K;
        if (o77Var != null) {
            o77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        y89Var.f();
    }
}
