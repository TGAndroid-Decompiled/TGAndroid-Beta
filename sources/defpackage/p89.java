package defpackage;

import android.content.Context;
import android.view.View;
public final class p89 extends lc9 {
    public final x89 f3;

    public p89(x89 x89Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.f3 = x89Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        x89 x89Var = this.f3;
        n77 n77Var = x89Var.K;
        if (n77Var != null) {
            n77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        x89Var.f();
    }
}
