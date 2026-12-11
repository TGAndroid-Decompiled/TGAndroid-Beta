package defpackage;

import android.animation.ValueAnimator;
public final class r48 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x48 b;

    public r48(x48 x48Var, byte b) {
        this.a = b;
        this.b = x48Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        x48 x48Var2 = x48Var;
                        switch (b2) {
                            case 0:
                                x48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var = x48Var2.a;
                                if (q79Var != null) {
                                    q79Var.V();
                                    return;
                                }
                                return;
                            default:
                                x48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var2 = x48Var2.a;
                                if (q79Var2 != null) {
                                    q79Var2.V();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                x48Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        x48 x48Var2 = x48Var;
                        switch (b2) {
                            case 0:
                                x48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var = x48Var2.a;
                                if (q79Var != null) {
                                    q79Var.V();
                                    return;
                                }
                                return;
                            default:
                                x48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var2 = x48Var2.a;
                                if (q79Var2 != null) {
                                    q79Var2.V();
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
