package defpackage;

import android.animation.ValueAnimator;
import java.util.HashSet;
public final class ne5 extends je3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final xe5 L;

    public ne5(xe5 xe5Var) {
        this.L = xe5Var;
    }

    @Override
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.F1.invalidate();
    }

    @Override
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.q.isEmpty();
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (!isEmpty || !isEmpty2 || !isEmpty3) {
            this.F = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new gc4(this, (byte) 18));
            this.G.addListener(new cx4(this, (byte) 5));
            this.G.setDuration(350L);
            this.G.setInterpolator(t63.f);
            this.G.start();
            xe5 xe5Var = this.L;
            xe5Var.F1.invalidate();
            xe5Var.P3.invalidate();
        }
        super.m();
    }
}
