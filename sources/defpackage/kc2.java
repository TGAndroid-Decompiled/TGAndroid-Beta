package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kc2 extends AnimatorListenerAdapter {
    public final md2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final qc2 f;

    public kc2(qc2 qc2Var, md2 md2Var, float f, float f2, float f3, float f4) {
        this.f = qc2Var;
        this.a = md2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        md2 md2Var = this.a;
        md2Var.getTransitionParams().e();
        md2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        ob2 ob2Var = this.f.P;
        if (ob2Var != null) {
            ob2Var.h.setAlpha(1.0f);
        }
        md2Var.invalidate();
    }
}
