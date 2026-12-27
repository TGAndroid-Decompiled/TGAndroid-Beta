package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class fp3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final float b;
    public final float c;
    public final zp3 d;

    public fp3(zp3 zp3Var, float f, boolean z, float f2) {
        this.d = zp3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int V1 = (int) an.V1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = V1 - this.a;
        this.a = V1;
        zp3 zp3Var = this.d;
        zp3Var.i0[0].a.scrollBy(0, i);
        View view = zp3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
