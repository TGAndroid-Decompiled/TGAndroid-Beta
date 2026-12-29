package defpackage;

import android.animation.ValueAnimator;
public final class v78 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a88 b;

    public v78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a88 a88Var2 = a88Var;
                        switch (b2) {
                            case 0:
                                a88Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var = a88Var2.a;
                                if (v87Var != null) {
                                    v87Var.b0();
                                    return;
                                }
                                return;
                            default:
                                a88Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var2 = a88Var2.a;
                                if (v87Var2 != null) {
                                    v87Var2.b0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                a88Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a88 a88Var2 = a88Var;
                        switch (b2) {
                            case 0:
                                a88Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var = a88Var2.a;
                                if (v87Var != null) {
                                    v87Var.b0();
                                    return;
                                }
                                return;
                            default:
                                a88Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                v87 v87Var2 = a88Var2.a;
                                if (v87Var2 != null) {
                                    v87Var2.b0();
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
