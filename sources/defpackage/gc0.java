package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gc0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final mc0 d;

    public gc0(mc0 mc0Var, float f, float f2, boolean z) {
        this.d = mc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        mc0 mc0Var = this.d;
        mc0Var.O = floatValue;
        float T1 = pl.T1(this.a, this.b, floatValue);
        aVar = ((e) mc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(mc0Var.O);
        if (mc0Var.G && !this.c) {
            mc0Var.n0(false, 1.0f - mc0Var.O);
        }
        mc0Var.r.setTranslationY(T1);
        mc0Var.y.setTranslationY(T1);
        mc0Var.fragmentView.invalidate();
        aVar2 = ((e) mc0Var).actionBar;
        aVar2.invalidate();
    }
}
