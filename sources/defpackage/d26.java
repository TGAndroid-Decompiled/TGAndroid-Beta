package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;
public final class d26 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s b;

    public d26(s sVar, byte b) {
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
                fs4 fs4Var = sVar.M;
                if (floatValue > 0.01f) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                fs4Var.setAlpha(f);
                h26 h26Var = sVar.z2;
                if (h26Var != null) {
                    h26Var.invalidate();
                    return;
                }
                return;
            case 2:
                sVar.w2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = cm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.y2;
                fs4 fs4Var2 = sVar.M;
                gradientDrawable.setBounds(M, M, fs4Var2.getWidth() - M, fs4Var2.getHeight() - M);
                sVar.y2.setAlpha((int) (sVar.w2 * 255.0f));
                fs4Var2.invalidate();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                r5a r5aVar = sVar.V;
                if (r5aVar != null) {
                    r5aVar.E(floatValue2);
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
                t4a t4aVar = sVar.y;
                t4aVar.setArcFade(floatValue3);
                t4aVar.setArcReveal((sVar.s2 * 0.3f) + 0.7f);
                return;
        }
    }
}
