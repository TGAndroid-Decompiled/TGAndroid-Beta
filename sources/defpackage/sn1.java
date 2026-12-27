package defpackage;

import android.animation.ValueAnimator;
public final class sn1 {
    public final byte a;
    public int b;
    public float c;
    public float d;
    public ValueAnimator e;
    public float f = 0.0f;
    public final un1 g;

    public sn1(un1 un1Var, int i) {
        this.g = un1Var;
        this.a = i;
    }

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        ofFloat.setDuration(600L);
        this.e.setInterpolator(gi0.G1);
        this.e.addUpdateListener(new f0(this, (byte) 28));
        this.e.start();
    }
}
