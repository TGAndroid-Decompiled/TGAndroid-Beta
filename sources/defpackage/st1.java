package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class st1 extends ezb {
    public final zv1 L;

    public st1(zv1 zv1Var, k0c k0cVar, Activity activity) {
        super(activity, k0cVar);
        this.L = zv1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        zv1 zv1Var = this.L;
        int top = zv1Var.b0.getTop() - zv1Var.n1.getMeasuredHeight();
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
