package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class st1 extends qpb {
    public final zv1 L;

    public st1(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(activity, wqbVar);
        this.L = zv1Var;
    }

    public final void d() {
        int i = -(hm.L(16.0f) + getMeasuredHeight());
        zv1 zv1Var = this.L;
        int top = zv1Var.a0.getTop() - zv1Var.m1.getMeasuredHeight();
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
