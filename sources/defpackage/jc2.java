package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jc2 extends AnimatorListenerAdapter {
    public final ld2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final pc2 f;

    public jc2(pc2 pc2Var, ld2 ld2Var, float f, float f2, float f3, float f4) {
        this.f = pc2Var;
        this.a = ld2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ld2 ld2Var = this.a;
        ld2Var.getTransitionParams().e();
        ld2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        nb2 nb2Var = this.f.P;
        if (nb2Var != null) {
            nb2Var.h.setAlpha(1.0f);
        }
        ld2Var.invalidate();
    }
}
