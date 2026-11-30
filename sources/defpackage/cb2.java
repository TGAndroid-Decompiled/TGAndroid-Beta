package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cb2 extends AnimatorListenerAdapter {
    public final fc2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final jb2 f;

    public cb2(jb2 jb2Var, fc2 fc2Var, float f, float f2, float f3, float f4) {
        this.f = jb2Var;
        this.a = fc2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fc2 fc2Var = this.a;
        fc2Var.getTransitionParams().e();
        fc2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        ga2 ga2Var = this.f.P;
        if (ga2Var != null) {
            ga2Var.h.setAlpha(1.0f);
        }
        fc2Var.invalidate();
    }
}
