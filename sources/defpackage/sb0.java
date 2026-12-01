package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class sb0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final yb0 d;

    public sb0(yb0 yb0Var, float f, float f2, boolean z) {
        this.d = yb0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        yb0 yb0Var = this.d;
        yb0Var.O = floatValue;
        float S1 = gl.S1(this.a, this.b, floatValue);
        aVar = ((e) yb0Var).actionBar;
        aVar.getTitleTextView().setAlpha(yb0Var.O);
        if (yb0Var.G && !this.c) {
            yb0Var.n0(false, 1.0f - yb0Var.O);
        }
        yb0Var.r.setTranslationY(S1);
        yb0Var.y.setTranslationY(S1);
        yb0Var.fragmentView.invalidate();
        aVar2 = ((e) yb0Var).actionBar;
        aVar2.invalidate();
    }
}
