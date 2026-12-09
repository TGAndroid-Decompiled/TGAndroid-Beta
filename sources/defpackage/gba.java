package defpackage;

import android.content.Context;
import android.view.View;
public final class gba extends hf9 implements xeb {
    public final xba g3;
    public final xba h3;

    public gba(xba xbaVar, Context context, g83 g83Var) {
        super(context, g83Var);
        this.h3 = xbaVar;
        this.g3 = xbaVar;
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
