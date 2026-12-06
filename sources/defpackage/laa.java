package defpackage;

import android.content.Context;
import android.view.View;
public final class laa extends ce9 implements beb {
    public final cba g3;
    public final cba h3;

    public laa(cba cbaVar, Context context, b83 b83Var) {
        super(context, b83Var);
        this.h3 = cbaVar;
        this.g3 = cbaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = ul.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
