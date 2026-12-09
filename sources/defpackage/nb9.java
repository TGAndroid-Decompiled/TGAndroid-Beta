package defpackage;

import android.content.Context;
import android.view.View;
public final class nb9 extends hf9 {
    public final vb9 g3;

    public nb9(vb9 vb9Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.g3 = vb9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vb9 vb9Var = this.g3;
        j97 j97Var = vb9Var.K;
        if (j97Var != null) {
            j97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        vb9Var.f();
    }
}
