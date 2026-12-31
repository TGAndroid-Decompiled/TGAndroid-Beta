package defpackage;

import android.animation.ValueAnimator;
import java.util.HashSet;
public final class hd5 extends ad3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final rd5 L;

    public hd5(rd5 rd5Var) {
        this.L = rd5Var;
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
            ofFloat.addUpdateListener(new nb4(this, (byte) 19));
            this.G.addListener(new qg4(this, (byte) 10));
            this.G.setDuration(350L);
            this.G.setInterpolator(t43.f);
            this.G.start();
            rd5 rd5Var = this.L;
            rd5Var.I1.invalidate();
            rd5Var.S3.invalidate();
        }
        super.m();
    }
}
