package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ek3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final yk3 d;

    public ek3(yk3 yk3Var, float f, boolean z, float f2) {
        this.d = yk3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int S1 = (int) gl.S1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = S1 - this.a;
        this.a = S1;
        yk3 yk3Var = this.d;
        yk3Var.f0[0].a.scrollBy(0, i);
        View view = yk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
