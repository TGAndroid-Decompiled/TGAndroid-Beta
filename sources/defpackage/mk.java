package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class mk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mk(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        float M;
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                Drawable drawable = (Drawable) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float abs = Math.abs(floatValue - 0.5f) + 0.5f;
                imageView.setScaleX(abs);
                imageView.setScaleY(abs);
                if (floatValue >= 0.5f && !atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    imageView.setImageDrawable(drawable);
                    return;
                }
                return;
            case 1:
                bc2 bc2Var = (bc2) obj3;
                fd2 fd2Var = (fd2) obj2;
                yc2 yc2Var = (yc2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = bc2Var.l;
                int i2 = bc2Var.s;
                if (z) {
                    fd2Var.h0 = (-i2) * floatValue2;
                    fd2Var.i0 = (-bc2Var.t) * floatValue2;
                    fd2Var.k0 = (-bc2Var.u) * floatValue2;
                    fd2Var.j0 = (-bc2Var.v) * floatValue2;
                } else {
                    fd2Var.h0 = ((-i2) * floatValue2) - yc2Var.getAnimationOffsetX();
                    fd2Var.i0 = ((-bc2Var.t) * floatValue2) - yc2Var.getAnimationOffsetX();
                    fd2Var.k0 = ((-bc2Var.u) * floatValue2) - yc2Var.getTranslationY();
                    fd2Var.j0 = ((-bc2Var.v) * floatValue2) - yc2Var.getTranslationY();
                }
                yc2Var.invalidate();
                return;
            case 2:
                z16 z16Var = (z16) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                z16Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z16Var.V0.invalidate();
                z16Var.S0.invalidate();
                z16Var.T0.invalidate();
                while (i < z16Var.V0.getChildCount()) {
                    View childAt = z16Var.V0.getChildAt(i);
                    if (i == z16Var.X0) {
                        f = z16Var.Y0;
                    } else if (i == z16Var.W0) {
                        f = 1.0f - z16Var.Y0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = q53.f.getInterpolation(z16Var.Y0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-gl.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                l18 l18Var = (l18) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                l18Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l18Var.M0.invalidate();
                l18Var.J0.invalidate();
                l18Var.K0.invalidate();
                while (i < l18Var.M0.getChildCount()) {
                    View childAt2 = l18Var.M0.getChildAt(i);
                    if (i == l18Var.P0) {
                        f2 = l18Var.Q0;
                    } else if (i == l18Var.O0) {
                        f2 = 1.0f - l18Var.Q0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = q53.f.getInterpolation(l18Var.Q0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-gl.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                xa8 xa8Var = ((ba8) obj3).a;
                xa8Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                xa8Var.invalidate();
                if (xa8Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    xa8Var.g3 = true;
                    try {
                        xa8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                iq8 iq8Var = (iq8) obj3;
                fq8 fq8Var = (fq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = iq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq8Var.setAlpha(floatValue3);
                fq8Var.setScaleX(floatValue3);
                fq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != iq8Var.e) {
                        if (childAt3 == iq8Var.c) {
                            M = 0.0f - (gl.M(15.0f) * animatedFraction);
                        } else {
                            M = (gl.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((fq8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                nqb nqbVar = (nqb) obj3;
                nqbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((as1) obj2).getEditField().setAlpha(nqbVar.a);
                ((b77) obj).invalidate();
                return;
            default:
                ryb rybVar = (ryb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                em2 em2Var = (em2) obj;
                rybVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    rybVar.setDrawable(em2Var);
                    return;
                }
                return;
        }
    }
}
