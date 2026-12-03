package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class ut1 extends nsb {
    public final cw1 L;

    public ut1(cw1 cw1Var, stb stbVar, Activity activity) {
        super(activity, stbVar);
        this.L = cw1Var;
    }

    public final void d() {
        int i = -(pl.M(16.0f) + getMeasuredHeight());
        cw1 cw1Var = this.L;
        int top = cw1Var.a0.getTop() - cw1Var.m1.getMeasuredHeight();
        setTranslationY(top - ((1.0f - getPrepareProgress()) * (top + i)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
