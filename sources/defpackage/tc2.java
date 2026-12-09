package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tc2 extends AnimatorListenerAdapter {
    public final vd2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final zc2 f;

    public tc2(zc2 zc2Var, vd2 vd2Var, float f, float f2, float f3, float f4) {
        this.f = zc2Var;
        this.a = vd2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        vd2 vd2Var = this.a;
        vd2Var.getTransitionParams().e();
        vd2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        xb2 xb2Var = this.f.P;
        if (xb2Var != null) {
            xb2Var.h.setAlpha(1.0f);
        }
        vd2Var.invalidate();
    }
}
