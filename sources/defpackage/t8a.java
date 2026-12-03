package defpackage;

import android.content.Context;
import android.view.View;
public final class t8a extends mc9 implements dcb {
    public final k9a f3;
    public final k9a g3;

    public t8a(k9a k9aVar, Context context, x73 x73Var) {
        super(context, x73Var);
        this.g3 = k9aVar;
        this.f3 = k9aVar;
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
