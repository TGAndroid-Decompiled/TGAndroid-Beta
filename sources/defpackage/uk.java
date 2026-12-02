package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class uk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uk(Object obj, Object obj2, Object obj3, byte b) {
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
                t26 t26Var = (t26) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                t26Var.c1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t26Var.Z0.invalidate();
                t26Var.W0.invalidate();
                t26Var.X0.invalidate();
                while (i < t26Var.Z0.getChildCount()) {
                    View childAt = t26Var.Z0.getChildAt(i);
                    if (i == t26Var.b1) {
                        f = t26Var.c1;
                    } else if (i == t26Var.a1) {
                        f = 1.0f - t26Var.c1;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = j63.f.getInterpolation(t26Var.c1);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * ol.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-ol.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                c28 c28Var = (c28) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                c28Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c28Var.Q0.invalidate();
                c28Var.N0.invalidate();
                c28Var.O0.invalidate();
                while (i < c28Var.Q0.getChildCount()) {
                    View childAt2 = c28Var.Q0.getChildAt(i);
                    if (i == c28Var.T0) {
                        f2 = c28Var.U0;
                    } else if (i == c28Var.S0) {
                        f2 = 1.0f - c28Var.U0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = j63.f.getInterpolation(c28Var.U0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * ol.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-ol.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                ob8 ob8Var = ((sa8) obj3).a;
                ob8Var.p3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ob8Var.invalidate();
                if (ob8Var.p3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ob8Var.k3 = true;
                    try {
                        ob8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                yq8 yq8Var = (yq8) obj3;
                vq8 vq8Var = (vq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = yq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq8Var.setAlpha(floatValue3);
                vq8Var.setScaleX(floatValue3);
                vq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != yq8Var.e) {
                        if (childAt3 == yq8Var.c) {
                            M = 0.0f - (ol.M(15.0f) * animatedFraction);
                        } else {
                            M = (ol.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((vq8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                irb irbVar = (irb) obj3;
                irbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ns1) obj2).getEditField().setAlpha(irbVar.a);
                ((u77) obj).invalidate();
                return;
            default:
                mzb mzbVar = (mzb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                sm2 sm2Var = (sm2) obj;
                mzbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    mzbVar.setDrawable(sm2Var);
                    return;
                }
                return;
        }
    }
}
