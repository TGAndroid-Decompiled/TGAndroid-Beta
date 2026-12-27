package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class se2 extends AnimatorListenerAdapter {
    public final wf2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ye2 f;

    public se2(ye2 ye2Var, wf2 wf2Var, float f, float f2, float f3, float f4) {
        this.f = ye2Var;
        this.a = wf2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wf2 wf2Var = this.a;
        wf2Var.getTransitionParams().e();
        wf2Var.getPhotoImage().h0(this.b, this.c, this.d, this.e);
        vd2 vd2Var = this.f.P;
        if (vd2Var != null) {
            vd2Var.h.setAlpha(1.0f);
        }
        wf2Var.invalidate();
    }
}
