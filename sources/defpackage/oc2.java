package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oc2 extends AnimatorListenerAdapter {
    public final qd2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final uc2 f;

    public oc2(uc2 uc2Var, qd2 qd2Var, float f, float f2, float f3, float f4) {
        this.f = uc2Var;
        this.a = qd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        qd2 qd2Var = this.a;
        qd2Var.getTransitionParams().e();
        qd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        sb2 sb2Var = this.f.P;
        if (sb2Var != null) {
            sb2Var.h.setAlpha(1.0f);
        }
        qd2Var.invalidate();
    }
}
