package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
public final class d05 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g05 b;

    public d05(g05 g05Var, byte b) {
        this.a = b;
        this.b = g05Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue;
        byte b = this.a;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g05Var.R = floatValue2;
                g05Var.d(or2.f(floatValue2, g05Var.P[2], g05Var.Q[2]));
                g05Var.n.setTextColor(or2.f(g05Var.R, g05Var.P[3], g05Var.Q[3]));
                int[] iArr = g05Var.P;
                int f = or2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = g05Var.Q;
                int f2 = or2.f(g05Var.R, f, or2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = g05Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                bg9[] bg9VarArr = g05Var.I;
                if (bg9VarArr != null) {
                    for (bg9 bg9Var : bg9VarArr) {
                        l8c.G1(bg9Var.getBackground(), f2, false);
                    }
                }
                g05Var.invalidate();
                return;
            case 1:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g05Var.y = floatValue3;
                g05Var.h.setTranslationY(g05Var.x + floatValue3);
                g05Var.n.setTranslationY(floatValue3);
                g05Var.invalidate();
                return;
            case 2:
                g05Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g05Var.invalidate();
                return;
            default:
                g05Var.c0 = y50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                g05Var.invalidate();
                return;
        }
    }
}
