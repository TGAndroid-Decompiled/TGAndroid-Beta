package defpackage;

import android.animation.ValueAnimator;
public final class d58 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i58 b;

    public d58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i58 i58Var2 = i58Var;
                        switch (b2) {
                            case 0:
                                i58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var = i58Var2.a;
                                if (tm4Var != null) {
                                    tm4Var.O();
                                    return;
                                }
                                return;
                            default:
                                i58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var2 = i58Var2.a;
                                if (tm4Var2 != null) {
                                    tm4Var2.O();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                i58Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i58 i58Var2 = i58Var;
                        switch (b2) {
                            case 0:
                                i58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var = i58Var2.a;
                                if (tm4Var != null) {
                                    tm4Var.O();
                                    return;
                                }
                                return;
                            default:
                                i58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var2 = i58Var2.a;
                                if (tm4Var2 != null) {
                                    tm4Var2.O();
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
