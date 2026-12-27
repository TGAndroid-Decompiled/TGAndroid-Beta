package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class iv1 extends eqd {
    public final rx1 O;

    public iv1(rx1 rx1Var, krd krdVar, Activity activity) {
        super(activity, krdVar);
        this.O = rx1Var;
    }

    public final void d() {
        int i = -(an.M(16.0f) + getMeasuredHeight());
        rx1 rx1Var = this.O;
        int top = rx1Var.e0.getTop() - rx1Var.q1.getMeasuredHeight();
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
