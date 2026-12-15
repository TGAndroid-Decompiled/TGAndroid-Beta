package defpackage;

import android.animation.ValueAnimator;
import java.util.HashSet;
public final class if5 extends ve3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final sf5 L;

    public if5(sf5 sf5Var) {
        this.L = sf5Var;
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
            ofFloat.addUpdateListener(new kd4(this, (byte) 16));
            this.G.addListener(new nx4(this, (byte) 6));
            this.G.setDuration(350L);
            this.G.setInterpolator(f73.f);
            this.G.start();
            sf5 sf5Var = this.L;
            sf5Var.F1.invalidate();
            sf5Var.P3.invalidate();
        }
        super.m();
    }
}
