package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class ru1 extends y4c {
    public final zw1 O;

    public ru1(zw1 zw1Var, f6c f6cVar, Activity activity) {
        super(activity, f6cVar);
        this.O = zw1Var;
    }

    public final void d() {
        int i = -(cm.M(16.0f) + getMeasuredHeight());
        zw1 zw1Var = this.O;
        int top = zw1Var.d0.getTop() - zw1Var.p1.getMeasuredHeight();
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
