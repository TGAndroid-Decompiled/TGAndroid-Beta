package defpackage;

import android.animation.ValueAnimator;
public final class l38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q38 b;

    public l38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        q38 q38Var2 = q38Var;
                        switch (b2) {
                            case 0:
                                q38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var = q38Var2.a;
                                if (g88Var != null) {
                                    g88Var.x0();
                                    return;
                                }
                                return;
                            default:
                                q38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var2 = q38Var2.a;
                                if (g88Var2 != null) {
                                    g88Var2.x0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                q38Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        q38 q38Var2 = q38Var;
                        switch (b2) {
                            case 0:
                                q38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var = q38Var2.a;
                                if (g88Var != null) {
                                    g88Var.x0();
                                    return;
                                }
                                return;
                            default:
                                q38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var2 = q38Var2.a;
                                if (g88Var2 != null) {
                                    g88Var2.x0();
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
