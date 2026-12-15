package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class hl implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hl(Object obj, Object obj2, Object obj3, byte b) {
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
                bd2 bd2Var = (bd2) obj3;
                fe2 fe2Var = (fe2) obj2;
                yd2 yd2Var = (yd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = bd2Var.l;
                int i2 = bd2Var.s;
                if (z) {
                    fe2Var.h0 = (-i2) * floatValue2;
                    fe2Var.i0 = (-bd2Var.t) * floatValue2;
                    fe2Var.k0 = (-bd2Var.u) * floatValue2;
                    fe2Var.j0 = (-bd2Var.v) * floatValue2;
                } else {
                    fe2Var.h0 = ((-i2) * floatValue2) - yd2Var.getAnimationOffsetX();
                    fe2Var.i0 = ((-bd2Var.t) * floatValue2) - yd2Var.getAnimationOffsetX();
                    fe2Var.k0 = ((-bd2Var.u) * floatValue2) - yd2Var.getTranslationY();
                    fe2Var.j0 = ((-bd2Var.v) * floatValue2) - yd2Var.getTranslationY();
                }
                yd2Var.invalidate();
                return;
            case 2:
                m56 m56Var = (m56) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                m56Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m56Var.G0.invalidate();
                m56Var.D0.invalidate();
                m56Var.E0.invalidate();
                while (i < m56Var.G0.getChildCount()) {
                    View childAt = m56Var.G0.getChildAt(i);
                    if (i == m56Var.I0) {
                        f = m56Var.J0;
                    } else if (i == m56Var.H0) {
                        f = 1.0f - m56Var.J0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = f73.f.getInterpolation(m56Var.J0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-bm.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                u58 u58Var = (u58) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                u58Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u58Var.x0.invalidate();
                u58Var.u0.invalidate();
                u58Var.v0.invalidate();
                while (i < u58Var.x0.getChildCount()) {
                    View childAt2 = u58Var.x0.getChildAt(i);
                    if (i == u58Var.A0) {
                        f2 = u58Var.B0;
                    } else if (i == u58Var.z0) {
                        f2 = 1.0f - u58Var.B0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = f73.f.getInterpolation(u58Var.B0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-bm.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                hf8 hf8Var = ((me8) obj3).a;
                hf8Var.W2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                hf8Var.invalidate();
                if (hf8Var.W2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    hf8Var.R2 = true;
                    try {
                        hf8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                pu8 pu8Var = (pu8) obj3;
                mu8 mu8Var = (mu8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = pu8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mu8Var.setAlpha(floatValue3);
                mu8Var.setScaleX(floatValue3);
                mu8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != pu8Var.e) {
                        if (childAt3 == pu8Var.c) {
                            M = 0.0f - (bm.M(15.0f) * animatedFraction);
                        } else {
                            M = (bm.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((mu8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                svb svbVar = (svb) obj3;
                svbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ws1) obj2).getEditField().setAlpha(svbVar.a);
                ((fa7) obj).invalidate();
                return;
            default:
                z3c z3cVar = (z3c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                nn2 nn2Var = (nn2) obj;
                z3cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    z3cVar.setDrawable(nn2Var);
                    return;
                }
                return;
        }
    }
}
