package defpackage;

import android.animation.ValueAnimator;
public final class qi1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final tw7 c;

    public qi1(tw7 tw7Var, byte b) {
        this.a = b;
        this.c = tw7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                fj1 fj1Var = (fj1) tw7Var;
                fj1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fj1Var.n0.invalidate();
                if (!this.b && fj1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                oe8 oe8Var = (oe8) tw7Var;
                oe8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oe8Var.Y.invalidate();
                if (!this.b && oe8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                xnb xnbVar = (xnb) tw7Var;
                xnbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnb hnbVar = xnbVar.E2;
                if (hnbVar != null) {
                    hnbVar.invalidate();
                }
                if (!this.b && xnbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                k3c k3cVar = (k3c) tw7Var;
                k3cVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k3cVar.j2.invalidate();
                if (!this.b && k3cVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
