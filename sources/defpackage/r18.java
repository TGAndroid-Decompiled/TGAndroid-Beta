package defpackage;

import android.animation.ValueAnimator;
public final class r18 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w18 b;

    public r18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        w18 w18Var2 = w18Var;
                        switch (b2) {
                            case 0:
                                w18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var = w18Var2.a;
                                if (jc9Var != null) {
                                    jc9Var.f0();
                                    return;
                                }
                                return;
                            default:
                                w18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var2 = w18Var2.a;
                                if (jc9Var2 != null) {
                                    jc9Var2.f0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                w18Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        w18 w18Var2 = w18Var;
                        switch (b2) {
                            case 0:
                                w18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var = w18Var2.a;
                                if (jc9Var != null) {
                                    jc9Var.f0();
                                    return;
                                }
                                return;
                            default:
                                w18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var2 = w18Var2.a;
                                if (jc9Var2 != null) {
                                    jc9Var2.f0();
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
