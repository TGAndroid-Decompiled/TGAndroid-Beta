package defpackage;

import android.animation.ValueAnimator;
public final class d68 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i68 b;

    public d68(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i68 i68Var2 = i68Var;
                        switch (b2) {
                            case 0:
                                i68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var = i68Var2.a;
                                if (p77Var != null) {
                                    p77Var.e0();
                                    return;
                                }
                                return;
                            default:
                                i68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var2 = i68Var2.a;
                                if (p77Var2 != null) {
                                    p77Var2.e0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                i68Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i68 i68Var2 = i68Var;
                        switch (b2) {
                            case 0:
                                i68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var = i68Var2.a;
                                if (p77Var != null) {
                                    p77Var.e0();
                                    return;
                                }
                                return;
                            default:
                                i68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var2 = i68Var2.a;
                                if (p77Var2 != null) {
                                    p77Var2.e0();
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
