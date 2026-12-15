package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;
public final class rc0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final xc0 d;

    public rc0(xc0 xc0Var, float f, float f2, boolean z) {
        this.d = xc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        eva evaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xc0 xc0Var = this.d;
        xc0Var.N = floatValue;
        float U1 = bm.U1(this.a, this.b, floatValue);
        evaVar = ((e) xc0Var).simpleActionBar;
        evaVar.setTitlesAlpha(xc0Var.N);
        if (xc0Var.G && !this.c) {
            xc0Var.q0(false, 1.0f - xc0Var.N);
        }
        xc0Var.r.setTranslationY(U1);
        xc0Var.y.setTranslationY(U1);
        xc0Var.fragmentView.invalidate();
    }
}
