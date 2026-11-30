package defpackage;

import android.content.Context;
import android.view.View;
public final class t5a extends l99 implements y8b {
    public final k6a f3;
    public final k6a g3;

    public t5a(k6a k6aVar, Context context, g63 g63Var) {
        super(context, g63Var);
        this.g3 = k6aVar;
        this.f3 = k6aVar;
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
