package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rc2 extends AnimatorListenerAdapter {
    public final td2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final xc2 f;

    public rc2(xc2 xc2Var, td2 td2Var, float f, float f2, float f3, float f4) {
        this.f = xc2Var;
        this.a = td2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        td2 td2Var = this.a;
        td2Var.getTransitionParams().e();
        td2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        vb2 vb2Var = this.f.P;
        if (vb2Var != null) {
            vb2Var.h.setAlpha(1.0f);
        }
        td2Var.invalidate();
    }
}
