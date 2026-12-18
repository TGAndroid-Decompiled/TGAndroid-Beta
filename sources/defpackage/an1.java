package defpackage;

import android.animation.ValueAnimator;
public final class an1 {
    public final byte a;
    public int b;
    public float c;
    public float d;
    public ValueAnimator e;
    public float f = 0.0f;
    public final cn1 g;

    public an1(cn1 cn1Var, int i) {
        this.g = cn1Var;
        this.a = i;
    }

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        ofFloat.setDuration(600L);
        this.e.setInterpolator(ih0.G1);
        this.e.addUpdateListener(new f0(this, (byte) 27));
        this.e.start();
    }
}
