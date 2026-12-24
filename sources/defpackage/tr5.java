package defpackage;

import android.content.Context;
public final class tr5 extends teb {
    public final wr5 r;

    public tr5(wr5 wr5Var, Context context) {
        super(context);
        this.r = wr5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
    }
}
