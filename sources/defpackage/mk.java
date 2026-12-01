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
                y16 y16Var = (y16) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                y16Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y16Var.V0.invalidate();
                y16Var.S0.invalidate();
                y16Var.T0.invalidate();
                while (i < y16Var.V0.getChildCount()) {
                    View childAt = y16Var.V0.getChildAt(i);
                    if (i == y16Var.X0) {
                        f = y16Var.Y0;
                    } else if (i == y16Var.W0) {
                        f = 1.0f - y16Var.Y0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = q53.f.getInterpolation(y16Var.Y0);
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
                i18 i18Var = (i18) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                i18Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i18Var.M0.invalidate();
                i18Var.J0.invalidate();
                i18Var.K0.invalidate();
                while (i < i18Var.M0.getChildCount()) {
                    View childAt2 = i18Var.M0.getChildAt(i);
                    if (i == i18Var.P0) {
                        f2 = i18Var.Q0;
                    } else if (i == i18Var.O0) {
                        f2 = 1.0f - i18Var.Q0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = q53.f.getInterpolation(i18Var.Q0);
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
                ua8 ua8Var = ((y98) obj3).a;
                ua8Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ua8Var.invalidate();
                if (ua8Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ua8Var.g3 = true;
                    try {
                        ua8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                fq8 fq8Var = (fq8) obj3;
                cq8 cq8Var = (cq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = fq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq8Var.setAlpha(floatValue3);
                cq8Var.setScaleX(floatValue3);
                cq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != fq8Var.e) {
                        if (childAt3 == fq8Var.c) {
                            M = 0.0f - (gl.M(15.0f) * animatedFraction);
                        } else {
                            M = (gl.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((cq8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                kqb kqbVar = (kqb) obj3;
                kqbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((as1) obj2).getEditField().setAlpha(kqbVar.a);
                ((a77) obj).invalidate();
                return;
            default:
                oyb oybVar = (oyb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                em2 em2Var = (em2) obj;
                oybVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    oybVar.setDrawable(em2Var);
                    return;
                }
                return;
        }
    }
}
