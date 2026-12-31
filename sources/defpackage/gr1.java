package defpackage;

import android.graphics.RectF;
import android.view.View;
public final class gr1 implements q7, jj1 {
    public final wu1 a;

    public gr1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override
    public final void K0(boolean z) {
        ma2 ma2Var = this.a.Y;
        ma2Var.e = !z;
        ma2Var.invalidate();
    }

    @Override
    public final void V() {
        ny9.d(new im1(this.a, (byte) 0));
    }

    @Override
    public final View b2() {
        return this.a.Y;
    }

    @Override
    public final void v1(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override
    public final void x() {
    }
}
