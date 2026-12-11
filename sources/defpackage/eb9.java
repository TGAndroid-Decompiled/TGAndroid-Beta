package defpackage;

import android.content.Context;
import android.view.View;
public final class eb9 extends ye9 {
    public final mb9 g3;

    public eb9(mb9 mb9Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.g3 = mb9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mb9 mb9Var = this.g3;
        x87 x87Var = mb9Var.K;
        if (x87Var != null) {
            x87Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        mb9Var.f();
    }
}
