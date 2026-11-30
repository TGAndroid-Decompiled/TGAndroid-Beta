package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class nk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nk(Object obj, Object obj2, Object obj3, byte b) {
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
                ib2 ib2Var = (ib2) obj3;
                mc2 mc2Var = (mc2) obj2;
                fc2 fc2Var = (fc2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ib2Var.l;
                int i2 = ib2Var.s;
                if (z) {
                    mc2Var.h0 = (-i2) * floatValue2;
                    mc2Var.i0 = (-ib2Var.t) * floatValue2;
                    mc2Var.k0 = (-ib2Var.u) * floatValue2;
                    mc2Var.j0 = (-ib2Var.v) * floatValue2;
                } else {
                    mc2Var.h0 = ((-i2) * floatValue2) - fc2Var.getAnimationOffsetX();
                    mc2Var.i0 = ((-ib2Var.t) * floatValue2) - fc2Var.getAnimationOffsetX();
                    mc2Var.k0 = ((-ib2Var.u) * floatValue2) - fc2Var.getTranslationY();
                    mc2Var.j0 = ((-ib2Var.v) * floatValue2) - fc2Var.getTranslationY();
                }
                fc2Var.invalidate();
                return;
            case 2:
                b16 b16Var = (b16) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                b16Var.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b16Var.V0.invalidate();
                b16Var.S0.invalidate();
                b16Var.T0.invalidate();
                while (i < b16Var.V0.getChildCount()) {
                    View childAt = b16Var.V0.getChildAt(i);
                    if (i == b16Var.X0) {
                        f = b16Var.Y0;
                    } else if (i == b16Var.W0) {
                        f = 1.0f - b16Var.Y0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = v43.f.getInterpolation(b16Var.Y0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * hl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-hl.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 3:
                h08 h08Var = (h08) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                h08Var.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h08Var.M0.invalidate();
                h08Var.J0.invalidate();
                h08Var.K0.invalidate();
                while (i < h08Var.M0.getChildCount()) {
                    View childAt2 = h08Var.M0.getChildAt(i);
                    if (i == h08Var.P0) {
                        f2 = h08Var.Q0;
                    } else if (i == h08Var.O0) {
                        f2 = 1.0f - h08Var.Q0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = v43.f.getInterpolation(h08Var.Q0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * hl.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-hl.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                t98 t98Var = ((y88) obj3).a;
                t98Var.l3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                t98Var.invalidate();
                if (t98Var.l3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    t98Var.g3 = true;
                    try {
                        t98Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                ep8 ep8Var = (ep8) obj3;
                bp8 bp8Var = (bp8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = ep8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bp8Var.setAlpha(floatValue3);
                bp8Var.setScaleX(floatValue3);
                bp8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != ep8Var.e) {
                        if (childAt3 == ep8Var.c) {
                            M = 0.0f - (hl.M(15.0f) * animatedFraction);
                        } else {
                            M = (hl.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((bp8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                hpb hpbVar = (hpb) obj3;
                hpbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((pr1) obj2).getEditField().setAlpha(hpbVar.a);
                ((r12) obj).invalidate();
                return;
            default:
                lxb lxbVar = (lxb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                ll2 ll2Var = (ll2) obj;
                lxbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    lxbVar.setDrawable(ll2Var);
                    return;
                }
                return;
        }
    }
}
