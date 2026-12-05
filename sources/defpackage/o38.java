package defpackage;

import android.animation.ValueAnimator;
public final class o38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u38 b;

    public o38(u38 u38Var, byte b) {
        this.a = b;
        this.b = u38Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        u38 u38Var2 = u38Var;
                        switch (b2) {
                            case 0:
                                u38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var = u38Var2.a;
                                if (vp8Var != null) {
                                    vp8Var.c0();
                                    return;
                                }
                                return;
                            default:
                                u38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var2 = u38Var2.a;
                                if (vp8Var2 != null) {
                                    vp8Var2.c0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                u38Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        u38 u38Var2 = u38Var;
                        switch (b2) {
                            case 0:
                                u38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var = u38Var2.a;
                                if (vp8Var != null) {
                                    vp8Var.c0();
                                    return;
                                }
                                return;
                            default:
                                u38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var2 = u38Var2.a;
                                if (vp8Var2 != null) {
                                    vp8Var2.c0();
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
