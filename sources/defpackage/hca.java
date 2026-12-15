package defpackage;

import android.content.Context;
import android.view.View;
public final class hca extends eg9 implements igb {
    public final yca g3;
    public final yca h3;

    public hca(yca ycaVar, Context context, s83 s83Var) {
        super(context, s83Var);
        this.h3 = ycaVar;
        this.g3 = ycaVar;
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
