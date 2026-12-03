package defpackage;

import android.animation.ValueAnimator;
public final class g28 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l28 b;

    public g28(l28 l28Var, byte b) {
        this.a = b;
        this.b = l28Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        l28 l28Var2 = l28Var;
                        switch (b2) {
                            case 0:
                                l28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var = l28Var2.a;
                                if (xt8Var != null) {
                                    xt8Var.Z();
                                    return;
                                }
                                return;
                            default:
                                l28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var2 = l28Var2.a;
                                if (xt8Var2 != null) {
                                    xt8Var2.Z();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                l28Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        l28 l28Var2 = l28Var;
                        switch (b2) {
                            case 0:
                                l28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var = l28Var2.a;
                                if (xt8Var != null) {
                                    xt8Var.Z();
                                    return;
                                }
                                return;
                            default:
                                l28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var2 = l28Var2.a;
                                if (xt8Var2 != null) {
                                    xt8Var2.Z();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
