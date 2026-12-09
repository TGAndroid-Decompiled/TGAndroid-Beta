package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class cu1 extends dvb {
    public final kw1 L;

    public cu1(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(activity, iwbVar);
        this.L = kw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        kw1 kw1Var = this.L;
        int top = kw1Var.a0.getTop() - kw1Var.m1.getMeasuredHeight();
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
