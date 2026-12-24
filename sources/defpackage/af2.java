package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class af2 extends AnimatorListenerAdapter {
    public final eg2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final gf2 f;

    public af2(gf2 gf2Var, eg2 eg2Var, float f, float f2, float f3, float f4) {
        this.f = gf2Var;
        this.a = eg2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        eg2 eg2Var = this.a;
        eg2Var.getTransitionParams().e();
        eg2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        de2 de2Var = this.f.P;
        if (de2Var != null) {
            de2Var.h.setAlpha(1.0f);
        }
        eg2Var.invalidate();
    }
}
