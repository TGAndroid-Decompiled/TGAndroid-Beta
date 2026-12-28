package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;
public final class mx5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s b;

    public mx5(s sVar, byte b) {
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
                gp4 gp4Var = sVar.M;
                if (floatValue > 0.01f) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                gp4Var.setAlpha(f);
                qx5 qx5Var = sVar.F2;
                if (qx5Var != null) {
                    qx5Var.invalidate();
                    return;
                }
                return;
            case 2:
                sVar.C2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = nm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.E2;
                gp4 gp4Var2 = sVar.M;
                gradientDrawable.setBounds(M, M, gp4Var2.getWidth() - M, gp4Var2.getHeight() - M);
                sVar.E2.setAlpha((int) (sVar.C2 * 255.0f));
                gp4Var2.invalidate();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                ox9 ox9Var = sVar.V;
                if (ox9Var != null) {
                    ox9Var.G(floatValue2);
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
                rw9 rw9Var = sVar.y;
                rw9Var.setArcFade(floatValue3);
                rw9Var.setArcReveal((sVar.y2 * 0.3f) + 0.7f);
                return;
            default:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                return;
        }
    }
}
