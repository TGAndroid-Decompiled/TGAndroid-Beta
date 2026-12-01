package defpackage;

import android.animation.ValueAnimator;
public final class q18 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v18 b;

    public q18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v18 v18Var2 = v18Var;
                        switch (b2) {
                            case 0:
                                v18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var = v18Var2.a;
                                if (ic9Var != null) {
                                    ic9Var.f0();
                                    return;
                                }
                                return;
                            default:
                                v18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var2 = v18Var2.a;
                                if (ic9Var2 != null) {
                                    ic9Var2.f0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                v18Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v18 v18Var2 = v18Var;
                        switch (b2) {
                            case 0:
                                v18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var = v18Var2.a;
                                if (ic9Var != null) {
                                    ic9Var.f0();
                                    return;
                                }
                                return;
                            default:
                                v18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var2 = v18Var2.a;
                                if (ic9Var2 != null) {
                                    ic9Var2.f0();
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
