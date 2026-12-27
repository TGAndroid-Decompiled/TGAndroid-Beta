package defpackage;

import android.content.Context;
public final class kr5 extends neb {
    public final nr5 r;

    public kr5(nr5 nr5Var, Context context) {
        super(context);
        this.r = nr5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
    }
}
