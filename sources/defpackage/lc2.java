package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lc2 extends AnimatorListenerAdapter {
    public final pd2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final rc2 f;

    public lc2(rc2 rc2Var, pd2 pd2Var, float f, float f2, float f3, float f4) {
        this.f = rc2Var;
        this.a = pd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pd2 pd2Var = this.a;
        pd2Var.getTransitionParams().e();
        pd2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        tb2 tb2Var = this.f.P;
        if (tb2Var != null) {
            tb2Var.h.setAlpha(1.0f);
        }
        pd2Var.invalidate();
    }
}
