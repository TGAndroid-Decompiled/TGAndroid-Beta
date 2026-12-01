package defpackage;

import android.animation.ValueAnimator;
public final class n18 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s18 b;

    public n18(s18 s18Var, byte b) {
        this.a = b;
        this.b = s18Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final s18 s18Var = this.b;
        switch (b) {
            case 0:
                s18Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        s18 s18Var2 = s18Var;
                        switch (b2) {
                            case 0:
                                s18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fc9 fc9Var = s18Var2.a;
                                if (fc9Var != null) {
                                    fc9Var.f0();
                                    return;
                                }
                                return;
                            default:
                                s18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fc9 fc9Var2 = s18Var2.a;
                                if (fc9Var2 != null) {
                                    fc9Var2.f0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                s18Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        s18 s18Var2 = s18Var;
                        switch (b2) {
                            case 0:
                                s18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fc9 fc9Var = s18Var2.a;
                                if (fc9Var != null) {
                                    fc9Var.f0();
                                    return;
                                }
                                return;
                            default:
                                s18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fc9 fc9Var2 = s18Var2.a;
                                if (fc9Var2 != null) {
                                    fc9Var2.f0();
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
