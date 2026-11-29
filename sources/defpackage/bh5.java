package defpackage;

import android.content.Context;
public final class bh5 extends zxa {
    public final eh5 r;

    public bh5(eh5 eh5Var, Context context) {
        super(context);
        this.r = eh5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
    }
}
