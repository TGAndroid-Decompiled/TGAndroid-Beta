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
                ef2 ef2Var = (ef2) obj3;
                kg2 kg2Var = (kg2) obj2;
                dg2 dg2Var = (dg2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ef2Var.l;
                int i2 = ef2Var.s;
                if (z) {
                    kg2Var.h0 = (-i2) * floatValue2;
                    kg2Var.i0 = (-ef2Var.t) * floatValue2;
                    kg2Var.k0 = (-ef2Var.u) * floatValue2;
                    kg2Var.j0 = (-ef2Var.v) * floatValue2;
                } else {
                    kg2Var.h0 = ((-i2) * floatValue2) - dg2Var.getAnimationOffsetX();
                    kg2Var.i0 = ((-ef2Var.t) * floatValue2) - dg2Var.getAnimationOffsetX();
                    kg2Var.k0 = ((-ef2Var.u) * floatValue2) - dg2Var.getTranslationY();
                    kg2Var.j0 = ((-ef2Var.v) * floatValue2) - dg2Var.getTranslationY();
                }
                dg2Var.invalidate();
                return;
            case 2:
                wb6 wb6Var = (wb6) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                wb6Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb6Var.J0.invalidate();
                wb6Var.G0.invalidate();
                wb6Var.H0.invalidate();
                while (i < wb6Var.J0.getChildCount()) {
                    View childAt = wb6Var.J0.getChildAt(i);
                    if (i == wb6Var.L0) {
                        f = wb6Var.M0;
                    } else if (i == wb6Var.K0) {
                        f = 1.0f - wb6Var.M0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = k93.f.getInterpolation(wb6Var.M0);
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
                xc8 xc8Var = (xc8) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                xc8Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc8Var.A0.invalidate();
                xc8Var.x0.invalidate();
                xc8Var.y0.invalidate();
                while (i < xc8Var.A0.getChildCount()) {
                    View childAt2 = xc8Var.A0.getChildAt(i);
                    if (i == xc8Var.D0) {
                        f2 = xc8Var.E0;
                    } else if (i == xc8Var.C0) {
                        f2 = 1.0f - xc8Var.E0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = k93.f.getInterpolation(xc8Var.E0);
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
                jm8 jm8Var = ((pl8) obj3).a;
                jm8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                jm8Var.invalidate();
                if (jm8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    jm8Var.U2 = true;
                    try {
                        jm8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                v19 v19Var = (v19) obj3;
                s19 s19Var = (s19) obj2;
                PremiumPreviewFragment premiumPreviewFragment = v19Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s19Var.setAlpha(floatValue3);
                s19Var.setScaleX(floatValue3);
                s19Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt3 != v19Var.e) {
                        if (childAt3 == v19Var.c) {
                            M = 0.0f - (cn.M(15.0f) * animatedFraction);
                        } else {
                            M = (cn.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((s19Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 6:
                o4c o4cVar = (o4c) obj3;
                o4cVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ju1) obj2).getEditField().setAlpha(o4cVar.a);
                ((sg7) obj).invalidate();
                return;
            default:
                ddc ddcVar = (ddc) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                qp2 qp2Var = (qp2) obj;
                ddcVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    ddcVar.setDrawable(qp2Var);
                    return;
                }
                return;
        }
    }
}
