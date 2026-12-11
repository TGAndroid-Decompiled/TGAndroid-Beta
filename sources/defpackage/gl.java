package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class gl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public gl(Object obj, Object obj2, Object obj3, byte b) {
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
                wc2 wc2Var = (wc2) obj3;
                ae2 ae2Var = (ae2) obj2;
                td2 td2Var = (td2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = wc2Var.l;
                int i2 = wc2Var.s;
                if (z) {
                    ae2Var.h0 = (-i2) * floatValue2;
                    ae2Var.i0 = (-wc2Var.t) * floatValue2;
                    ae2Var.k0 = (-wc2Var.u) * floatValue2;
                    ae2Var.j0 = (-wc2Var.v) * floatValue2;
                } else {
                    ae2Var.h0 = ((-i2) * floatValue2) - td2Var.getAnimationOffsetX();
                    ae2Var.i0 = ((-wc2Var.t) * floatValue2) - td2Var.getAnimationOffsetX();
                    ae2Var.k0 = ((-wc2Var.u) * floatValue2) - td2Var.getTranslationY();
                    ae2Var.j0 = ((-wc2Var.v) * floatValue2) - td2Var.getTranslationY();
                }
                td2Var.invalidate();
                return;
            case 2:
                l46 l46Var = (l46) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                l46Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l46Var.F0.invalidate();
                l46Var.C0.invalidate();
                l46Var.D0.invalidate();
                while (i < l46Var.F0.getChildCount()) {
                    View childAt = l46Var.F0.getChildAt(i);
                    if (i == l46Var.H0) {
                        f = l46Var.I0;
                    } else if (i == l46Var.G0) {
                        f = 1.0f - l46Var.I0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = r63.f.getInterpolation(l46Var.I0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * am.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-am.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                m48 m48Var = (m48) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                m48Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m48Var.w0.invalidate();
                m48Var.t0.invalidate();
                m48Var.u0.invalidate();
                while (i < m48Var.w0.getChildCount()) {
                    View childAt2 = m48Var.w0.getChildAt(i);
                    if (i == m48Var.z0) {
                        f2 = m48Var.A0;
                    } else if (i == m48Var.y0) {
                        f2 = 1.0f - m48Var.A0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = r63.f.getInterpolation(m48Var.A0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * am.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-am.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                zd8 zd8Var = ((ed8) obj3).a;
                zd8Var.V2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                zd8Var.invalidate();
                if (zd8Var.V2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    zd8Var.Q2 = true;
                    try {
                        zd8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                jt8 jt8Var = (jt8) obj3;
                gt8 gt8Var = (gt8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = jt8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt8Var.setAlpha(floatValue3);
                gt8Var.setScaleX(floatValue3);
                gt8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != jt8Var.e) {
                        if (childAt3 == jt8Var.c) {
                            M = 0.0f - (am.M(15.0f) * animatedFraction);
                        } else {
                            M = (am.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((gt8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                ttb ttbVar = (ttb) obj3;
                ttbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ws1) obj2).getEditField().setAlpha(ttbVar.a);
                ((d97) obj).invalidate();
                return;
            default:
                w1c w1cVar = (w1c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                bn2 bn2Var = (bn2) obj;
                w1cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    w1cVar.setDrawable(bn2Var);
                    return;
                }
                return;
        }
    }
}
