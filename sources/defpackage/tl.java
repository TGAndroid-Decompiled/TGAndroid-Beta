package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class tl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tl(Object obj, Object obj2, Object obj3, byte b) {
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
                qc2 qc2Var = (qc2) obj3;
                wd2 wd2Var = (wd2) obj2;
                pd2 pd2Var = (pd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = qc2Var.l;
                int i2 = qc2Var.s;
                if (z) {
                    wd2Var.h0 = (-i2) * floatValue2;
                    wd2Var.i0 = (-qc2Var.t) * floatValue2;
                    wd2Var.k0 = (-qc2Var.u) * floatValue2;
                    wd2Var.j0 = (-qc2Var.v) * floatValue2;
                } else {
                    wd2Var.h0 = ((-i2) * floatValue2) - pd2Var.getAnimationOffsetX();
                    wd2Var.i0 = ((-qc2Var.t) * floatValue2) - pd2Var.getAnimationOffsetX();
                    wd2Var.k0 = ((-qc2Var.u) * floatValue2) - pd2Var.getTranslationY();
                    wd2Var.j0 = ((-qc2Var.v) * floatValue2) - pd2Var.getTranslationY();
                }
                pd2Var.invalidate();
                return;
            case 2:
                u56 u56Var = (u56) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                u56Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u56Var.J0.invalidate();
                u56Var.G0.invalidate();
                u56Var.H0.invalidate();
                while (i < u56Var.J0.getChildCount()) {
                    View childAt = u56Var.J0.getChildAt(i);
                    if (i == u56Var.L0) {
                        f = u56Var.M0;
                    } else if (i == u56Var.K0) {
                        f = 1.0f - u56Var.M0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = i63.f.getInterpolation(u56Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-nm.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                q78 q78Var = (q78) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                q78Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q78Var.A0.invalidate();
                q78Var.x0.invalidate();
                q78Var.y0.invalidate();
                while (i < q78Var.A0.getChildCount()) {
                    View childAt2 = q78Var.A0.getChildAt(i);
                    if (i == q78Var.D0) {
                        f2 = q78Var.E0;
                    } else if (i == q78Var.C0) {
                        f2 = 1.0f - q78Var.E0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = i63.f.getInterpolation(q78Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-nm.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                tg8 tg8Var = ((zf8) obj3).a;
                tg8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                tg8Var.invalidate();
                if (tg8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    tg8Var.U2 = true;
                    try {
                        tg8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                yv8 yv8Var = (yv8) obj3;
                wv8 wv8Var = (wv8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = yv8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wv8Var.setAlpha(floatValue3);
                wv8Var.setScaleX(floatValue3);
                wv8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt3 != yv8Var.e) {
                        if (childAt3 == yv8Var.c) {
                            M = 0.0f - (nm.M(15.0f) * animatedFraction);
                        } else {
                            M = (nm.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((wv8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                hje hjeVar = (hje) obj3;
                hjeVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ts1) obj2).getEditField().setAlpha(hjeVar.a);
                ((fb7) obj).invalidate();
                return;
            default:
                sre sreVar = (sre) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                wm2 wm2Var = (wm2) obj;
                sreVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    sreVar.setDrawable(wm2Var);
                    return;
                }
                return;
        }
    }
}
