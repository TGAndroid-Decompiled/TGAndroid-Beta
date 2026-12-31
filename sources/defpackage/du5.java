package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;
public final class du5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s b;

    public du5(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.H.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.J2 = floatValue;
                vm4 vm4Var = sVar.N;
                if (floatValue > 0.01f) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                vm4Var.setAlpha(f);
                hu5 hu5Var = sVar.G2;
                if (hu5Var != null) {
                    hu5Var.invalidate();
                    return;
                }
                return;
            case 2:
                sVar.D2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = pm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.F2;
                vm4 vm4Var2 = sVar.N;
                gradientDrawable.setBounds(M, M, vm4Var2.getWidth() - M, vm4Var2.getHeight() - M);
                sVar.F2.setAlpha((int) (sVar.D2 * 255.0f));
                vm4Var2.invalidate();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.E0 = floatValue2;
                kt9 kt9Var = sVar.W;
                if (kt9Var != null) {
                    kt9Var.G(floatValue2);
                    return;
                }
                return;
            case 4:
                sVar.H.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.z2 = floatValue3;
                ms9 ms9Var = sVar.H;
                ms9Var.setArcFade(floatValue3);
                ms9Var.setArcReveal((sVar.z2 * 0.3f) + 0.7f);
                return;
            default:
                sVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                return;
        }
    }
}
