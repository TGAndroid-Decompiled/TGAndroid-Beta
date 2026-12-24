package defpackage;

import android.animation.ValueAnimator;
import java.util.HashSet;
public final class ol5 extends th3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final yl5 L;

    public ol5(yl5 yl5Var) {
        this.L = yl5Var;
    }

    @Override
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.I1.invalidate();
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
            ofFloat.addUpdateListener(new nh4(this, (byte) 18));
            this.G.addListener(new so4(this, (byte) 9));
            this.G.setDuration(350L);
            this.G.setInterpolator(m93.f);
            this.G.start();
            yl5 yl5Var = this.L;
            yl5Var.I1.invalidate();
            yl5Var.S3.invalidate();
        }
        super.m();
    }
}
