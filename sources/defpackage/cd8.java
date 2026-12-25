package defpackage;

import android.animation.ValueAnimator;
public final class cd8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hd8 b;

    public cd8(hd8 hd8Var, byte b) {
        this.a = b;
        this.b = hd8Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        hd8 hd8Var2 = hd8Var;
                        switch (b2) {
                            case 0:
                                hd8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var = hd8Var2.a;
                                if (dv8Var != null) {
                                    dv8Var.k2();
                                    return;
                                }
                                return;
                            default:
                                hd8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var2 = hd8Var2.a;
                                if (dv8Var2 != null) {
                                    dv8Var2.k2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                hd8Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        hd8 hd8Var2 = hd8Var;
                        switch (b2) {
                            case 0:
                                hd8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var = hd8Var2.a;
                                if (dv8Var != null) {
                                    dv8Var.k2();
                                    return;
                                }
                                return;
                            default:
                                hd8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var2 = hd8Var2.a;
                                if (dv8Var2 != null) {
                                    dv8Var2.k2();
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
