package defpackage;

import android.animation.ValueAnimator;
public final class t58 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y58 b;

    public t58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        y58 y58Var2 = y58Var;
                        switch (b2) {
                            case 0:
                                y58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var = y58Var2.a;
                                if (fv8Var != null) {
                                    fv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                y58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var2 = y58Var2.a;
                                if (fv8Var2 != null) {
                                    fv8Var2.o2();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                y58Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        y58 y58Var2 = y58Var;
                        switch (b2) {
                            case 0:
                                y58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var = y58Var2.a;
                                if (fv8Var != null) {
                                    fv8Var.o2();
                                    return;
                                }
                                return;
                            default:
                                y58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var2 = y58Var2.a;
                                if (fv8Var2 != null) {
                                    fv8Var2.o2();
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
