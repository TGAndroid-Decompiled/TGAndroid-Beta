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
                hb2 hb2Var = (hb2) obj3;
                lc2 lc2Var = (lc2) obj2;
                ec2 ec2Var = (ec2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = hb2Var.l;
                int i2 = hb2Var.s;
                if (z) {
                    lc2Var.h0 = (-i2) * floatValue2;
                    lc2Var.i0 = (-hb2Var.t) * floatValue2;
                    lc2Var.k0 = (-hb2Var.u) * floatValue2;
                    lc2Var.j0 = (-hb2Var.v) * floatValue2;
                } else {
                    lc2Var.h0 = ((-i2) * floatValue2) - ec2Var.getAnimationOffsetX();
                    lc2Var.i0 = ((-hb2Var.t) * floatValue2) - ec2Var.getAnimationOffsetX();
                    lc2Var.k0 = ((-hb2Var.u) * floatValue2) - ec2Var.getTranslationY();
                    lc2Var.j0 = ((-hb2Var.v) * floatValue2) - ec2Var.getTranslationY();
                }
                ec2Var.invalidate();
                return;
            case 2:
                yz5 yz5Var = (yz5) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                yz5Var.S0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz5Var.P0.invalidate();
                yz5Var.M0.invalidate();
                yz5Var.N0.invalidate();
                while (i < yz5Var.P0.getChildCount()) {
                    View childAt = yz5Var.P0.getChildAt(i);
                    if (i == yz5Var.R0) {
                        f = yz5Var.S0;
                    } else if (i == yz5Var.Q0) {
                        f = 1.0f - yz5Var.S0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = t43.f.getInterpolation(yz5Var.S0);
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
                az7 az7Var = (az7) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                az7Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az7Var.G0.invalidate();
                az7Var.D0.invalidate();
                az7Var.E0.invalidate();
                while (i < az7Var.G0.getChildCount()) {
                    View childAt2 = az7Var.G0.getChildAt(i);
                    if (i == az7Var.J0) {
                        f2 = az7Var.K0;
                    } else if (i == az7Var.I0) {
                        f2 = 1.0f - az7Var.K0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = t43.f.getInterpolation(az7Var.K0);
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
                m88 m88Var = ((r78) obj3).a;
                m88Var.f3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                m88Var.invalidate();
                if (m88Var.f3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    m88Var.a3 = true;
                    try {
                        m88Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                wn8 wn8Var = (wn8) obj3;
                tn8 tn8Var = (tn8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = wn8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn8Var.setAlpha(floatValue3);
                tn8Var.setScaleX(floatValue3);
                tn8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != wn8Var.e) {
                        if (childAt3 == wn8Var.c) {
                            M = 0.0f - (gl.M(15.0f) * animatedFraction);
                        } else {
                            M = (gl.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((tn8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                znb znbVar = (znb) obj3;
                znbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((pr1) obj2).getEditField().setAlpha(znbVar.a);
                ((r12) obj).invalidate();
                return;
            default:
                ewb ewbVar = (ewb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                kl2 kl2Var = (kl2) obj;
                ewbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    ewbVar.setDrawable(kl2Var);
                    return;
                }
                return;
        }
    }
}
