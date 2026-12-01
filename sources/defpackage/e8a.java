package defpackage;

import android.content.Context;
import android.view.View;
public final class e8a extends ub9 implements kbb {
    public final v8a f3;
    public final v8a g3;

    public e8a(v8a v8aVar, Context context, d73 d73Var) {
        super(context, d73Var);
        this.g3 = v8aVar;
        this.f3 = v8aVar;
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
