package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class vk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vk(Object obj, Object obj2, Object obj3, byte b) {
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
                oc2 oc2Var = (oc2) obj3;
                sd2 sd2Var = (sd2) obj2;
                ld2 ld2Var = (ld2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = oc2Var.l;
                int i2 = oc2Var.s;
                if (z) {
                    sd2Var.h0 = (-i2) * floatValue2;
                    sd2Var.i0 = (-oc2Var.t) * floatValue2;
                    sd2Var.k0 = (-oc2Var.u) * floatValue2;
                    sd2Var.j0 = (-oc2Var.v) * floatValue2;
                } else {
                    sd2Var.h0 = ((-i2) * floatValue2) - ld2Var.getAnimationOffsetX();
                    sd2Var.i0 = ((-oc2Var.t) * floatValue2) - ld2Var.getAnimationOffsetX();
                    sd2Var.k0 = ((-oc2Var.u) * floatValue2) - ld2Var.getTranslationY();
                    sd2Var.j0 = ((-oc2Var.v) * floatValue2) - ld2Var.getTranslationY();
                }
                ld2Var.invalidate();
                return;
            case 2:
                d36 d36Var = (d36) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                d36Var.c1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d36Var.Z0.invalidate();
                d36Var.W0.invalidate();
                d36Var.X0.invalidate();
                while (i < d36Var.Z0.getChildCount()) {
                    View childAt = d36Var.Z0.getChildAt(i);
                    if (i == d36Var.b1) {
                        f = d36Var.c1;
                    } else if (i == d36Var.a1) {
                        f = 1.0f - d36Var.c1;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = j63.f.getInterpolation(d36Var.c1);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-pl.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                j38 j38Var = (j38) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                j38Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j38Var.Q0.invalidate();
                j38Var.N0.invalidate();
                j38Var.O0.invalidate();
                while (i < j38Var.Q0.getChildCount()) {
                    View childAt2 = j38Var.Q0.getChildAt(i);
                    if (i == j38Var.T0) {
                        f2 = j38Var.U0;
                    } else if (i == j38Var.S0) {
                        f2 = 1.0f - j38Var.U0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = j63.f.getInterpolation(j38Var.U0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-pl.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                wc8 wc8Var = ((cc8) obj3).a;
                wc8Var.p3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                wc8Var.invalidate();
                if (wc8Var.p3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    wc8Var.k3 = true;
                    try {
                        wc8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                hs8 hs8Var = (hs8) obj3;
                es8 es8Var = (es8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = hs8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es8Var.setAlpha(floatValue3);
                es8Var.setScaleX(floatValue3);
                es8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != hs8Var.e) {
                        if (childAt3 == hs8Var.c) {
                            M = 0.0f - (pl.M(15.0f) * animatedFraction);
                        } else {
                            M = (pl.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((es8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                vsb vsbVar = (vsb) obj3;
                vsbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ns1) obj2).getEditField().setAlpha(vsbVar.a);
                ((f87) obj).invalidate();
                return;
            default:
                b1c b1cVar = (b1c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                sm2 sm2Var = (sm2) obj;
                b1cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    b1cVar.setDrawable(sm2Var);
                    return;
                }
                return;
        }
    }
}
