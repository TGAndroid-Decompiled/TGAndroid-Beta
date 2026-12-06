package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;
public final class id implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public id(os8 os8Var, ls8 ls8Var, ValueAnimator valueAnimator) {
        this.a = (byte) 6;
        this.b = os8Var;
        this.d = ls8Var;
        this.c = valueAnimator;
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
                Window window = (Window) obj;
                if (((wd) obj3).k1 == ((ValueAnimator) obj2)) {
                    window.setDimAmount(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    return;
                }
                return;
            case 1:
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
            case 2:
                tc2 tc2Var = (tc2) obj3;
                xd2 xd2Var = (xd2) obj2;
                qd2 qd2Var = (qd2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = tc2Var.l;
                int i2 = tc2Var.s;
                if (z) {
                    xd2Var.h0 = (-i2) * floatValue2;
                    xd2Var.i0 = (-tc2Var.t) * floatValue2;
                    xd2Var.k0 = (-tc2Var.u) * floatValue2;
                    xd2Var.j0 = (-tc2Var.v) * floatValue2;
                } else {
                    xd2Var.h0 = ((-i2) * floatValue2) - qd2Var.getAnimationOffsetX();
                    xd2Var.i0 = ((-tc2Var.t) * floatValue2) - qd2Var.getAnimationOffsetX();
                    xd2Var.k0 = ((-tc2Var.u) * floatValue2) - qd2Var.getTranslationY();
                    xd2Var.j0 = ((-tc2Var.v) * floatValue2) - qd2Var.getTranslationY();
                }
                qd2Var.invalidate();
                return;
            case 3:
                i36 i36Var = (i36) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                i36Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i36Var.F0.invalidate();
                i36Var.C0.invalidate();
                i36Var.D0.invalidate();
                while (i < i36Var.F0.getChildCount()) {
                    View childAt = i36Var.F0.getChildAt(i);
                    if (i == i36Var.H0) {
                        f = i36Var.I0;
                    } else if (i == i36Var.G0) {
                        f = 1.0f - i36Var.I0;
                    } else {
                        f = 0.0f;
                    }
                    childAt.setAlpha((f * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = n63.f.getInterpolation(i36Var.I0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f3 = 1.0f - interpolation;
                    float f4 = (f3 * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f4);
                    viewGroup.setScaleY(f4);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * ul.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f5 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f5);
                    viewGroup2.setScaleY(f5);
                    viewGroup2.setTranslationY((Math.min(f3, 0.25f) * (-ul.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f3, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 4:
                q38 q38Var = (q38) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                q38Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q38Var.w0.invalidate();
                q38Var.t0.invalidate();
                q38Var.u0.invalidate();
                while (i < q38Var.w0.getChildCount()) {
                    View childAt2 = q38Var.w0.getChildAt(i);
                    if (i == q38Var.z0) {
                        f2 = q38Var.A0;
                    } else if (i == q38Var.y0) {
                        f2 = 1.0f - q38Var.A0;
                    } else {
                        f2 = 0.0f;
                    }
                    childAt2.setAlpha((f2 * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = n63.f.getInterpolation(q38Var.A0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f6 = 1.0f - interpolation2;
                    float f7 = (f6 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f7);
                    viewGroup3.setScaleY(f7);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * ul.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f8 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f8);
                    viewGroup4.setScaleY(f8);
                    viewGroup4.setTranslationY((Math.min(f6, 0.25f) * (-ul.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f6, 0.25f) / 0.25f));
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                dd8 dd8Var = ((jc8) obj3).a;
                dd8Var.V2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                dd8Var.invalidate();
                if (dd8Var.V2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    dd8Var.Q2 = true;
                    try {
                        dd8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 6:
                os8 os8Var = (os8) obj3;
                ls8 ls8Var = (ls8) obj;
                PremiumPreviewFragment premiumPreviewFragment = os8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ls8Var.setAlpha(floatValue3);
                ls8Var.setScaleX(floatValue3);
                ls8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj2).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt3 = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt3 != os8Var.e) {
                        if (childAt3 == os8Var.c) {
                            M = 0.0f - (ul.M(15.0f) * animatedFraction);
                        } else {
                            M = (ul.M(8.0f) * animatedFraction) + 0.0f;
                        }
                        childAt3.setTranslationY((ls8Var.getMeasuredHeight() * animatedFraction) + M);
                    }
                    i++;
                }
                return;
            case 7:
                ctb ctbVar = (ctb) obj3;
                ctbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((ts1) obj2).getEditField().setAlpha(ctbVar.a);
                ((l87) obj).invalidate();
                return;
            default:
                i1c i1cVar = (i1c) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                wm2 wm2Var = (wm2) obj;
                i1cVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    i1cVar.setDrawable(wm2Var);
                    return;
                }
                return;
        }
    }

    public id(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
