package defpackage;

import android.animation.ValueAnimator;
public final class em1 {
    public final byte a;
    public int b;
    public float c;
    public float d;
    public ValueAnimator e;
    public float f = 0.0f;
    public final gm1 g;

    public em1(gm1 gm1Var, int i) {
        this.g = gm1Var;
        this.a = i;
    }

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        ofFloat.setDuration(600L);
        this.e.setInterpolator(xg0.D1);
        this.e.addUpdateListener(new g0(this, (byte) 29));
        this.e.start();
    }
}
