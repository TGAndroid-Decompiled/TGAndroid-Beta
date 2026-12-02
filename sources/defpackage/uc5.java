package defpackage;

import android.animation.ValueAnimator;
import java.util.HashSet;
public final class uc5 extends yd3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final ed5 L;

    public uc5(ed5 ed5Var) {
        this.L = ed5Var;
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
            ofFloat.addUpdateListener(new yh4(this, (byte) 10));
            this.G.addListener(new ei2(this, (byte) 29));
            this.G.setDuration(350L);
            this.G.setInterpolator(j63.f);
            this.G.start();
            ed5 ed5Var = this.L;
            ed5Var.F1.invalidate();
            ed5Var.P3.invalidate();
        }
        super.m();
    }
}
