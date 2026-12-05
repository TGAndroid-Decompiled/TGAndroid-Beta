package defpackage;

import android.content.Context;
import android.view.View;
public final class aaa extends td9 implements sdb {
    public final raa f3;
    public final raa g3;

    public aaa(raa raaVar, Context context, w73 w73Var) {
        super(context, w73Var);
        this.g3 = raaVar;
        this.f3 = raaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = pl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
