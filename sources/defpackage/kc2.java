package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kc2 extends AnimatorListenerAdapter {
    public final od2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final qc2 f;

    public kc2(qc2 qc2Var, od2 od2Var, float f, float f2, float f3, float f4) {
        this.f = qc2Var;
        this.a = od2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        od2 od2Var = this.a;
        od2Var.getTransitionParams().e();
        od2Var.getPhotoImage().g0(this.b, this.c, this.d, this.e);
        sb2 sb2Var = this.f.P;
        if (sb2Var != null) {
            sb2Var.h.setAlpha(1.0f);
        }
        od2Var.invalidate();
    }
}
