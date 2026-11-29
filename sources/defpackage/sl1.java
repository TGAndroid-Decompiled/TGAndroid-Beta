package defpackage;

import android.animation.ValueAnimator;
public final class sl1 {
    public final byte a;
    public int b;
    public float c;
    public float d;
    public ValueAnimator e;
    public float f = 0.0f;
    public final ul1 g;

    public sl1(ul1 ul1Var, int i) {
        this.g = ul1Var;
        this.a = i;
    }

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        ofFloat.setDuration(600L);
        this.e.setInterpolator(pg0.D1);
        this.e.addUpdateListener(new g0(this, (byte) 28));
        this.e.start();
    }
}
