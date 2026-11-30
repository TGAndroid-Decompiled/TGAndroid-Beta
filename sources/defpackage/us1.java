package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class us1 extends nqb {
    public final cv1 L;

    public us1(cv1 cv1Var, trb trbVar, Activity activity) {
        super(activity, trbVar);
        this.L = cv1Var;
    }

    public final void d() {
        int i = -(hl.M(16.0f) + getMeasuredHeight());
        cv1 cv1Var = this.L;
        int top = cv1Var.a0.getTop() - cv1Var.m1.getMeasuredHeight();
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
