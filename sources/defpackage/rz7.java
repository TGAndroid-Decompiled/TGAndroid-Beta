package defpackage;

import android.animation.ValueAnimator;
public final class rz7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wz7 b;

    public rz7(wz7 wz7Var, byte b) {
        this.a = b;
        this.b = wz7Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        wz7 wz7Var2 = wz7Var;
                        switch (b2) {
                            case 0:
                                wz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var = wz7Var2.a;
                                if (dr8Var != null) {
                                    dr8Var.a0();
                                    return;
                                }
                                return;
                            default:
                                wz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var2 = wz7Var2.a;
                                if (dr8Var2 != null) {
                                    dr8Var2.a0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                wz7Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        wz7 wz7Var2 = wz7Var;
                        switch (b2) {
                            case 0:
                                wz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var = wz7Var2.a;
                                if (dr8Var != null) {
                                    dr8Var.a0();
                                    return;
                                }
                                return;
                            default:
                                wz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var2 = wz7Var2.a;
                                if (dr8Var2 != null) {
                                    dr8Var2.a0();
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
