package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lc0 implements ValueAnimator.AnimatorUpdateListener {
    public final float a;
    public final float b;
    public final boolean c;
    public final rc0 d;

    public lc0(rc0 rc0Var, float f, float f2, boolean z) {
        this.d = rc0Var;
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a aVar;
        a aVar2;
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        rc0 rc0Var = this.d;
        rc0Var.O = floatValue;
        float T1 = ul.T1(this.a, this.b, floatValue);
        aVar = ((e) rc0Var).actionBar;
        aVar.getTitleTextView().setAlpha(rc0Var.O);
        if (rc0Var.G && !this.c) {
            rc0Var.n0(false, 1.0f - rc0Var.O);
        }
        rc0Var.r.setTranslationY(T1);
        rc0Var.y.setTranslationY(T1);
        rc0Var.fragmentView.invalidate();
        aVar2 = ((e) rc0Var).actionBar;
        aVar2.invalidate();
    }
}
