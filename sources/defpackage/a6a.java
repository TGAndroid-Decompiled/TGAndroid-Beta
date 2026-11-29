package defpackage;

import android.content.Context;
import android.view.View;
public final class a6a extends u99 implements g9b {
    public final r6a f3;
    public final r6a g3;

    public a6a(r6a r6aVar, Context context, f73 f73Var) {
        super(context, f73Var);
        this.g3 = r6aVar;
        this.f3 = r6aVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = hm.L(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
