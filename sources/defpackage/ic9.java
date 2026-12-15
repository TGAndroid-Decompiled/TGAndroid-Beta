package defpackage;

import android.content.Context;
import android.view.View;
public final class ic9 extends dg9 {
    public final qc9 g3;

    public ic9(qc9 qc9Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.g3 = qc9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qc9 qc9Var = this.g3;
        v97 v97Var = qc9Var.K;
        if (v97Var != null) {
            v97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        qc9Var.f();
    }
}
