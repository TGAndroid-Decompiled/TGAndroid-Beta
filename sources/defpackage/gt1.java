package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class gt1 extends urb {
    public final ov1 L;

    public gt1(ov1 ov1Var, atb atbVar, Activity activity) {
        super(activity, atbVar);
        this.L = ov1Var;
    }

    public final void d() {
        int i = -(gl.M(16.0f) + getMeasuredHeight());
        ov1 ov1Var = this.L;
        int top = ov1Var.a0.getTop() - ov1Var.m1.getMeasuredHeight();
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
