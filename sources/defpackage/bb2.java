package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bb2 extends AnimatorListenerAdapter {
    public final ec2 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ib2 f;

    public bb2(ib2 ib2Var, ec2 ec2Var, float f, float f2, float f3, float f4) {
        this.f = ib2Var;
        this.a = ec2Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ec2 ec2Var = this.a;
        ec2Var.getTransitionParams().e();
        ec2Var.getPhotoImage().i0(this.b, this.c, this.d, this.e);
        fa2 fa2Var = this.f.P;
        if (fa2Var != null) {
            fa2Var.h.setAlpha(1.0f);
        }
        ec2Var.invalidate();
    }
}
