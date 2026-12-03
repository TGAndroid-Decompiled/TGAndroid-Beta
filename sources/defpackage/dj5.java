package defpackage;

import android.content.Context;
public final class dj5 extends x0b {
    public final gj5 r;

    public dj5(gj5 gj5Var, Context context) {
        super(context);
        this.r = gj5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
    }
}
