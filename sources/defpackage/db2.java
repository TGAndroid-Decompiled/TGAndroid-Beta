package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class db2 extends AnimatorListenerAdapter {
    public final hc2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final jb2 f;

    public db2(jb2 jb2Var, hc2 hc2Var, float f, float f2, float f3, float f4) {
        this.f = jb2Var;
        this.a = hc2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hc2 hc2Var = this.a;
        hc2Var.getTransitionParams().e();
        hc2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        la2 la2Var = this.f.P;
        if (la2Var != null) {
            la2Var.h.setAlpha(1.0f);
        }
        hc2Var.invalidate();
    }
}
