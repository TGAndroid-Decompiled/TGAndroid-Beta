package defpackage;

import android.animation.ValueAnimator;
public final class fz7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kz7 b;

    public fz7(kz7 kz7Var, byte b) {
        this.a = b;
        this.b = kz7Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        kz7 kz7Var2 = kz7Var;
                        switch (b2) {
                            case 0:
                                kz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var = kz7Var2.a;
                                if (ui4Var != null) {
                                    ui4Var.v();
                                    return;
                                }
                                return;
                            default:
                                kz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var2 = kz7Var2.a;
                                if (ui4Var2 != null) {
                                    ui4Var2.v();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                kz7Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        kz7 kz7Var2 = kz7Var;
                        switch (b2) {
                            case 0:
                                kz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var = kz7Var2.a;
                                if (ui4Var != null) {
                                    ui4Var.v();
                                    return;
                                }
                                return;
                            default:
                                kz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var2 = kz7Var2.a;
                                if (ui4Var2 != null) {
                                    ui4Var2.v();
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
