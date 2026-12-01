package defpackage;

import android.content.Context;
import android.view.View;
public final class a8a extends qb9 implements gbb {
    public final r8a f3;
    public final r8a g3;

    public a8a(r8a r8aVar, Context context, d73 d73Var) {
        super(context, d73Var);
        this.g3 = r8aVar;
        this.f3 = r8aVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = gl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
