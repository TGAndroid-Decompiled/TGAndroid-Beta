package defpackage;

import android.content.Context;
import android.view.View;
public final class d8a extends tb9 implements jbb {
    public final u8a f3;
    public final u8a g3;

    public d8a(u8a u8aVar, Context context, d73 d73Var) {
        super(context, d73Var);
        this.g3 = u8aVar;
        this.f3 = u8aVar;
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
