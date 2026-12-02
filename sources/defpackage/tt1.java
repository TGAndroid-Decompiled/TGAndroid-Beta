package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class tt1 extends nsb {
    public final bw1 L;

    public tt1(bw1 bw1Var, stb stbVar, Activity activity) {
        super(activity, stbVar);
        this.L = bw1Var;
    }

    public final void d() {
        int i = -(ol.M(16.0f) + getMeasuredHeight());
        bw1 bw1Var = this.L;
        int top = bw1Var.a0.getTop() - bw1Var.m1.getMeasuredHeight();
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
