package defpackage;

import android.content.Context;
import android.view.View;
public final class he9 extends bi9 {
    public final pe9 f3;

    public he9(pe9 pe9Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.f3 = pe9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pe9 pe9Var = this.f3;
        ab7 ab7Var = pe9Var.K;
        if (ab7Var != null) {
            ab7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        pe9Var.f();
    }
}
