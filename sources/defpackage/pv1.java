package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class pv1 extends a7c {
    public final yx1 O;

    public pv1(yx1 yx1Var, h8c h8cVar, Activity activity) {
        super(activity, h8cVar);
        this.O = yx1Var;
    }

    public final void d() {
        int i = -(cn.M(16.0f) + getMeasuredHeight());
        yx1 yx1Var = this.O;
        int top = yx1Var.e0.getTop() - yx1Var.q1.getMeasuredHeight();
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
