package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class gm3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final an3 d;

    public gm3(an3 an3Var, float f, boolean z, float f2) {
        this.d = an3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int V1 = (int) nm.V1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = V1 - this.a;
        this.a = V1;
        an3 an3Var = this.d;
        an3Var.i0[0].a.scrollBy(0, i);
        View view = an3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
