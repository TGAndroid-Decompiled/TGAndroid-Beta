package defpackage;

import android.content.Context;
import android.view.View;
public final class gca extends dg9 implements hgb {
    public final xca g3;
    public final xca h3;

    public gca(xca xcaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = xcaVar;
        this.g3 = xcaVar;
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
