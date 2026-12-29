package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class vt1 extends mke {
    public final yv1 O;

    public vt1(yv1 yv1Var, ule uleVar, Activity activity) {
        super(activity, uleVar);
        this.O = yv1Var;
    }

    public final void d() {
        int i = -(nm.M(16.0f) + getMeasuredHeight());
        yv1 yv1Var = this.O;
        int top = yv1Var.e0.getTop() - yv1Var.q1.getMeasuredHeight();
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
