package defpackage;

import android.content.Context;
public final class rj5 extends t2b {
    public final uj5 r;

    public rj5(uj5 uj5Var, Context context) {
        super(context);
        this.r = uj5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
    }
}
