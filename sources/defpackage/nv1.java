package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class nv1 extends t5c {
    public final wx1 O;

    public nv1(wx1 wx1Var, z6c z6cVar, Activity activity) {
        super(activity, z6cVar);
        this.O = wx1Var;
    }

    public final void d() {
        int i = -(cn.M(16.0f) + getMeasuredHeight());
        wx1 wx1Var = this.O;
        int top = wx1Var.e0.getTop() - wx1Var.q1.getMeasuredHeight();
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
