package defpackage;

import android.content.Context;
public final class mq5 extends wcb {
    public final pq5 r;

    public mq5(pq5 pq5Var, Context context) {
        super(context);
        this.r = pq5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
    }
}
