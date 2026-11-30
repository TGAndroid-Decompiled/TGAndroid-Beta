package defpackage;

import android.content.Context;
public final class kh5 extends zya {
    public final nh5 r;

    public kh5(nh5 nh5Var, Context context) {
        super(context);
        this.r = nh5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
    }
}
