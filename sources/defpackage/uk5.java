package defpackage;

import android.content.Context;
public final class uk5 extends k3b {
    public final xk5 r;

    public uk5(xk5 xk5Var, Context context) {
        super(context);
        this.r = xk5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
    }
}
