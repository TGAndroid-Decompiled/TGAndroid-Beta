package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.e;
public final class fd0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final ld0 d;

    public fd0(ld0 ld0Var, float f, float f2, boolean z) {
        this.d = ld0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        poa poaVar;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ld0 ld0Var = this.d;
        ld0Var.Q = floatValue;
        float V1 = pm.V1(this.a, this.b, floatValue);
        poaVar = ((e) ld0Var).simpleActionBar;
        poaVar.setTitlesAlpha(ld0Var.Q);
        if (ld0Var.J && !this.c) {
            ld0Var.w0(false, 1.0f - ld0Var.Q);
        }
        ld0Var.r.setTranslationY(V1);
        ld0Var.y.setTranslationY(V1);
        ld0Var.fragmentView.invalidate();
    }
}
