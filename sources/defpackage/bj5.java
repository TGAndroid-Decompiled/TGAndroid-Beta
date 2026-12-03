package defpackage;

import android.content.Context;
public final class bj5 extends w0b {
    public final ej5 r;

    public bj5(ej5 ej5Var, Context context) {
        super(context);
        this.r = ej5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
    }
}
