package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;
public final class b36 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s b;

    public b36(s sVar, byte b) {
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
                sVar.I2 = floatValue;
                et4 et4Var = sVar.M;
                if (floatValue > 0.01f) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                et4Var.setAlpha(f);
                f36 f36Var = sVar.F2;
                if (f36Var != null) {
                    f36Var.invalidate();
                    return;
                }
                return;
            case 2:
                sVar.C2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = an.M(3.0f);
                GradientDrawable gradientDrawable = sVar.E2;
                et4 et4Var2 = sVar.M;
                gradientDrawable.setBounds(M, M, et4Var2.getWidth() - M, et4Var2.getHeight() - M);
                sVar.E2.setAlpha((int) (sVar.C2 * 255.0f));
                et4Var2.invalidate();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                y6a y6aVar = sVar.V;
                if (y6aVar != null) {
                    y6aVar.G(floatValue2);
                    return;
                }
                return;
            case 4:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.y2 = floatValue3;
                z5a z5aVar = sVar.y;
                z5aVar.setArcFade(floatValue3);
                z5aVar.setArcReveal((sVar.y2 * 0.3f) + 0.7f);
                return;
            default:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                return;
        }
    }
}
