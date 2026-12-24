package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
public final class dv4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gv4 b;

    public dv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue;
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv4Var.O = floatValue2;
                gv4Var.d(fp2.f(floatValue2, gv4Var.M[2], gv4Var.N[2]));
                gv4Var.n.setTextColor(fp2.f(gv4Var.O, gv4Var.M[3], gv4Var.N[3]));
                int[] iArr = gv4Var.M;
                int f = fp2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = gv4Var.N;
                int f2 = fp2.f(gv4Var.O, f, fp2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = gv4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                l99[] l99VarArr = gv4Var.F;
                if (l99VarArr != null) {
                    for (l99 l99Var : l99VarArr) {
                        p0c.F1(l99Var.getBackground(), f2, false);
                    }
                }
                gv4Var.invalidate();
                return;
            case 1:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv4Var.y = floatValue3;
                gv4Var.h.setTranslationY(gv4Var.x + floatValue3);
                gv4Var.n.setTranslationY(floatValue3);
                gv4Var.invalidate();
                return;
            case 2:
                gv4Var.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv4Var.invalidate();
                return;
            default:
                gv4Var.W = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                gv4Var.invalidate();
                return;
        }
    }
}
