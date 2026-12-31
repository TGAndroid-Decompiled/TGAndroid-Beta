package defpackage;

import android.content.Context;
public final class ui5 extends gya {
    public final wi5 r;

    public ui5(wi5 wi5Var, Context context) {
        super(context);
        this.r = wi5Var;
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
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
    }
}
