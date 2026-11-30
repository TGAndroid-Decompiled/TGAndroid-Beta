package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class lj3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final gk3 d;

    public lj3(gk3 gk3Var, float f, boolean z, float f2) {
        this.d = gk3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int S1 = (int) hl.S1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = S1 - this.a;
        this.a = S1;
        gk3 gk3Var = this.d;
        gk3Var.f0[0].a.scrollBy(0, i);
        View view = gk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
