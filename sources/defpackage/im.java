package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class im implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public im(Object obj, Object obj2, Object obj3, byte b) {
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
                ff2 ff2Var = (ff2) obj3;
                lg2 lg2Var = (lg2) obj2;
                eg2 eg2Var = (eg2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ff2Var.l;
                int i2 = ff2Var.s;
                if (z) {
                    lg2Var.h0 = (-i2) * floatValue2;
                    lg2Var.i0 = (-ff2Var.t) * floatValue2;
                    lg2Var.k0 = (-ff2Var.u) * floatValue2;
                    lg2Var.j0 = (-ff2Var.v) * floatValue2;
                } else {
                    lg2Var.h0 = ((-i2) * floatValue2) - eg2Var.getAnimationOffsetX();
                    lg2Var.i0 = ((-ff2Var.t) * floatValue2) - eg2Var.getAnimationOffsetX();
                    lg2Var.k0 = ((-ff2Var.u) * floatValue2) - eg2Var.getTranslationY();
                    lg2Var.j0 = ((-ff2Var.v) * floatValue2) - eg2Var.getTranslationY();
                }
                eg2Var.invalidate();
                return;
            case 2:
                zb6 zb6Var = (zb6) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                zb6Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb6Var.J0.invalidate();
                zb6Var.G0.invalidate();
                zb6Var.H0.invalidate();
                while (i < zb6Var.J0.getChildCount()) {
                    View childAt = zb6Var.J0.getChildAt(i);
                    if (i == zb6Var.L0) {
                        f = zb6Var.M0;
                    } else if (i == zb6Var.K0) {
                        f = 1.0f - zb6Var.M0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = m93.f.getInterpolation(zb6Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-cn.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                xd8 xd8Var = (xd8) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                xd8Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xd8Var.A0.invalidate();
                xd8Var.x0.invalidate();
                xd8Var.y0.invalidate();
                while (i < xd8Var.A0.getChildCount()) {
                    View childAt2 = xd8Var.A0.getChildAt(i);
                    if (i == xd8Var.D0) {
                        f2 = xd8Var.E0;
                    } else if (i == xd8Var.C0) {
                        f2 = 1.0f - xd8Var.E0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = m93.f.getInterpolation(xd8Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * cn.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-cn.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                jn8 jn8Var = ((pm8) obj3).a;
                jn8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                jn8Var.invalidate();
                if (jn8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    jn8Var.U2 = true;
                    try {
                        jn8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                v29 v29Var = (v29) obj3;
                s29 s29Var = (s29) obj2;
                PremiumPreviewFragment premiumPreviewFragment = v29Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s29Var.setAlpha(floatValue3);
                s29Var.setScaleX(floatValue3);
                s29Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt3 != v29Var.e) {
                        if (childAt3 == v29Var.c) {
                            M = 0.0f - (cn.M(15.0f) * animatedFraction);
                        } else {
                            M = (cn.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((s29Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                u5c u5cVar = (u5c) obj3;
                u5cVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((lu1) obj2).getEditField().setAlpha(u5cVar.a);
                ((hh7) obj).invalidate();
                return;
            default:
                nec necVar = (nec) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                sp2 sp2Var = (sp2) obj;
                necVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    necVar.setDrawable(sp2Var);
                    return;
                }
                return;
        }
    }
}
