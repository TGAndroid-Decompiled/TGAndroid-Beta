package defpackage;

import android.animation.ValueAnimator;
public final class q78 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v78 b;

    public q78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v78 v78Var2 = v78Var;
                        switch (b2) {
                            case 0:
                                v78Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var = v78Var2.a;
                                if (hm8Var != null) {
                                    hm8Var.A2();
                                    return;
                                }
                                return;
                            default:
                                v78Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var2 = v78Var2.a;
                                if (hm8Var2 != null) {
                                    hm8Var2.A2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                v78Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v78 v78Var2 = v78Var;
                        switch (b2) {
                            case 0:
                                v78Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var = v78Var2.a;
                                if (hm8Var != null) {
                                    hm8Var.A2();
                                    return;
                                }
                                return;
                            default:
                                v78Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var2 = v78Var2.a;
                                if (hm8Var2 != null) {
                                    hm8Var2.A2();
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
