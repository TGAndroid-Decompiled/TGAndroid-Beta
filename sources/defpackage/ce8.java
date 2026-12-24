package defpackage;

import android.animation.ValueAnimator;
public final class ce8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final he8 b;

    public ce8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        he8 he8Var2 = he8Var;
                        switch (b2) {
                            case 0:
                                he8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var = he8Var2.a;
                                if (dw8Var != null) {
                                    dw8Var.k2();
                                    return;
                                }
                                return;
                            default:
                                he8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var2 = he8Var2.a;
                                if (dw8Var2 != null) {
                                    dw8Var2.k2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                he8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        he8 he8Var2 = he8Var;
                        switch (b2) {
                            case 0:
                                he8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var = he8Var2.a;
                                if (dw8Var != null) {
                                    dw8Var.k2();
                                    return;
                                }
                                return;
                            default:
                                he8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var2 = he8Var2.a;
                                if (dw8Var2 != null) {
                                    dw8Var2.k2();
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
