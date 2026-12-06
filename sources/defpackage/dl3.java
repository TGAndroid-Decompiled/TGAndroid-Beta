package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class dl3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final xl3 d;

    public dl3(xl3 xl3Var, float f, boolean z, float f2) {
        this.d = xl3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int T1 = (int) ul.T1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = T1 - this.a;
        this.a = T1;
        xl3 xl3Var = this.d;
        xl3Var.f0[0].a.scrollBy(0, i);
        View view = xl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
