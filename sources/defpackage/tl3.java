package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class tl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final om3 d;

    public tl3(om3 om3Var, float f, boolean z, float f2) {
        this.d = om3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int V1 = (int) bm.V1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = V1 - this.a;
        this.a = V1;
        om3 om3Var = this.d;
        om3Var.f0[0].a.scrollBy(0, i);
        View view = om3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
