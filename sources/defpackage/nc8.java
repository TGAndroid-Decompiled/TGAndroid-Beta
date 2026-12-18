package defpackage;

import android.animation.ValueAnimator;
public final class nc8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sc8 b;

    public nc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        sc8 sc8Var2 = sc8Var;
                        switch (b2) {
                            case 0:
                                sc8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var = sc8Var2.a;
                                if (it8Var != null) {
                                    it8Var.B1();
                                    return;
                                }
                                return;
                            default:
                                sc8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var2 = sc8Var2.a;
                                if (it8Var2 != null) {
                                    it8Var2.B1();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                sc8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        sc8 sc8Var2 = sc8Var;
                        switch (b2) {
                            case 0:
                                sc8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var = sc8Var2.a;
                                if (it8Var != null) {
                                    it8Var.B1();
                                    return;
                                }
                                return;
                            default:
                                sc8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var2 = sc8Var2.a;
                                if (it8Var2 != null) {
                                    it8Var2.B1();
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
