package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class gl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final am3 d;

    public gl3(am3 am3Var, float f, boolean z, float f2) {
        this.d = am3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int U1 = (int) am.U1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = U1 - this.a;
        this.a = U1;
        am3 am3Var = this.d;
        am3Var.f0[0].a.scrollBy(0, i);
        View view = am3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
