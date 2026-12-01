package defpackage;

import android.animation.ValueAnimator;
public final class gl1 {
    public final byte a;
    public int b;
    public float c;
    public float d;
    public ValueAnimator e;
    public float f = 0.0f;
    public final il1 g;

    public gl1(il1 il1Var, int i) {
        this.g = il1Var;
        this.a = i;
    }

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        ofFloat.setDuration(600L);
        this.e.setInterpolator(zf0.D1);
        this.e.addUpdateListener(new g0(this, (byte) 28));
        this.e.start();
    }
}
