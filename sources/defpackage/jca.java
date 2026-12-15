package defpackage;

import android.content.Context;
import android.view.View;
public final class jca extends gg9 implements kgb {
    public final ada g3;
    public final ada h3;

    public jca(ada adaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = adaVar;
        this.g3 = adaVar;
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
