package defpackage;

import android.animation.ValueAnimator;
public final class h28 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m28 b;

    public h28(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        m28 m28Var2 = m28Var;
                        switch (b2) {
                            case 0:
                                m28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var = m28Var2.a;
                                if (yt8Var != null) {
                                    yt8Var.Z();
                                    return;
                                }
                                return;
                            default:
                                m28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var2 = m28Var2.a;
                                if (yt8Var2 != null) {
                                    yt8Var2.Z();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                m28Var.f.f(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        m28 m28Var2 = m28Var;
                        switch (b2) {
                            case 0:
                                m28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var = m28Var2.a;
                                if (yt8Var != null) {
                                    yt8Var.Z();
                                    return;
                                }
                                return;
                            default:
                                m28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var2 = m28Var2.a;
                                if (yt8Var2 != null) {
                                    yt8Var2.Z();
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
