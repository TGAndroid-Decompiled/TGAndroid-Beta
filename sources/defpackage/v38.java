package defpackage;

import android.animation.ValueAnimator;
public final class v38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a48 b;

    public v38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a48 a48Var2 = a48Var;
                        switch (b2) {
                            case 0:
                                a48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var = a48Var2.a;
                                if (cp8Var != null) {
                                    cp8Var.Y();
                                    return;
                                }
                                return;
                            default:
                                a48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var2 = a48Var2.a;
                                if (cp8Var2 != null) {
                                    cp8Var2.Y();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                a48Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a48 a48Var2 = a48Var;
                        switch (b2) {
                            case 0:
                                a48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var = a48Var2.a;
                                if (cp8Var != null) {
                                    cp8Var.Y();
                                    return;
                                }
                                return;
                            default:
                                a48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var2 = a48Var2.a;
                                if (cp8Var2 != null) {
                                    cp8Var2.Y();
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
