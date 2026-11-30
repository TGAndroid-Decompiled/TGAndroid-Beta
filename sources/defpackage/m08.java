package defpackage;

import android.animation.ValueAnimator;
public final class m08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r08 b;

    public m08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        r08 r08Var2 = r08Var;
                        switch (b2) {
                            case 0:
                                r08Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var = r08Var2.a;
                                if (es8Var != null) {
                                    es8Var.a0();
                                    return;
                                }
                                return;
                            default:
                                r08Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var2 = r08Var2.a;
                                if (es8Var2 != null) {
                                    es8Var2.a0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                r08Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        r08 r08Var2 = r08Var;
                        switch (b2) {
                            case 0:
                                r08Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var = r08Var2.a;
                                if (es8Var != null) {
                                    es8Var.a0();
                                    return;
                                }
                                return;
                            default:
                                r08Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var2 = r08Var2.a;
                                if (es8Var2 != null) {
                                    es8Var2.a0();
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
