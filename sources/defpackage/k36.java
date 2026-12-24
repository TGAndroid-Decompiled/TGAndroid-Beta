package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;
public final class k36 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s b;

    public k36(s sVar, byte b) {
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
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.C2 = floatValue;
                lt4 lt4Var = sVar.M;
                if (floatValue > 0.01f) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                lt4Var.setAlpha(f);
                o36 o36Var = sVar.z2;
                if (o36Var != null) {
                    o36Var.invalidate();
                    return;
                }
                return;
            case 2:
                sVar.w2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = cn.M(3.0f);
                GradientDrawable gradientDrawable = sVar.y2;
                lt4 lt4Var2 = sVar.M;
                gradientDrawable.setBounds(M, M, lt4Var2.getWidth() - M, lt4Var2.getHeight() - M);
                sVar.y2.setAlpha((int) (sVar.w2 * 255.0f));
                lt4Var2.invalidate();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                f7a f7aVar = sVar.V;
                if (f7aVar != null) {
                    f7aVar.E(floatValue2);
                    return;
                }
                return;
            case 4:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.c0();
                return;
            case 5:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.s2 = floatValue3;
                i6a i6aVar = sVar.y;
                i6aVar.setArcFade(floatValue3);
                i6aVar.setArcReveal((sVar.s2 * 0.3f) + 0.7f);
                return;
        }
    }
}
