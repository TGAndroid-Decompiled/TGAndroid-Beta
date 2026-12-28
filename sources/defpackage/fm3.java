package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class fm3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final zm3 d;

    public fm3(zm3 zm3Var, float f, boolean z, float f2) {
        this.d = zm3Var;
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
        zm3 zm3Var = this.d;
        zm3Var.i0[0].a.scrollBy(0, i);
        View view = zm3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
