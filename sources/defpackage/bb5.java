package defpackage;

import android.animation.ValueAnimator;
import java.util.HashSet;
public final class bb5 extends lc3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final lb5 L;

    public bb5(lb5 lb5Var) {
        this.L = lb5Var;
    }

    @Override
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.J1.invalidate();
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
            ofFloat.addUpdateListener(new gi4(this, (byte) 7));
            this.G.addListener(new mn2(this, (byte) 27));
            this.G.setDuration(350L);
            this.G.setInterpolator(v43.f);
            this.G.start();
            lb5 lb5Var = this.L;
            lb5Var.J1.invalidate();
            lb5Var.T3.invalidate();
        }
        super.m();
    }
}
