package defpackage;

import android.animation.ValueAnimator;
public final class pl5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl5 b;

    public pl5(rl5 rl5Var, byte b) {
        this.a = b;
        this.b = rl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        hw1 hw1Var;
        cv cvVar;
        byte b = this.a;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl5Var.x = floatValue;
                rl5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                rl5Var.e.setPadding(0, 0, 0, (int) (rl5Var.x * bm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl5Var.F = floatValue2;
                rl5Var.n.setScaleX(bm.V1(0.95f, 1.0f, floatValue2));
                rl5Var.n.setScaleY(bm.V1(0.95f, 1.0f, rl5Var.F));
                ls1 ls1Var = rl5Var.f;
                if (ls1Var != null && (hw1Var = ls1Var.a) != null && (cvVar = hw1Var.b4) != null) {
                    cvVar.setScaleX(bm.V1(1.0f, 0.95f, rl5Var.F));
                    rl5Var.f.a.b4.setScaleY(bm.V1(1.0f, 0.95f, rl5Var.F));
                }
                rl5Var.h.setAlpha(rl5Var.F);
                return;
        }
    }
}
