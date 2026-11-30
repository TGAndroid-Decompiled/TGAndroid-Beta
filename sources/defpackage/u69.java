package defpackage;

import android.content.Context;
import android.view.View;
public final class u69 extends ra9 {
    public final c79 f3;

    public u69(c79 c79Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.f3 = c79Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        c79 c79Var = this.f3;
        w57 w57Var = c79Var.K;
        if (w57Var != null) {
            w57Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        c79Var.f();
    }
}
