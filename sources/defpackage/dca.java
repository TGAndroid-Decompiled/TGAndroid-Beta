package defpackage;

import android.content.Context;
import android.view.View;
public final class dca extends ag9 implements egb {
    public final uca g3;
    public final uca h3;

    public dca(uca ucaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = ucaVar;
        this.g3 = ucaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
