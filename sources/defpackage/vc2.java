package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vc2 extends AnimatorListenerAdapter {
    public final yd2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final bd2 f;

    public vc2(bd2 bd2Var, yd2 yd2Var, float f, float f2, float f3, float f4) {
        this.f = bd2Var;
        this.a = yd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yd2 yd2Var = this.a;
        yd2Var.getTransitionParams().e();
        yd2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        yb2 yb2Var = this.f.P;
        if (yb2Var != null) {
            yb2Var.h.setAlpha(1.0f);
        }
        yd2Var.invalidate();
    }
}
