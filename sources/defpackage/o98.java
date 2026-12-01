package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o98 extends AnimatorListenerAdapter {
    public final byte a;
    public final ya8 b;

    public o98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        s98 s98Var;
        Runnable runnable;
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                ya8Var.j3 = 0.0f;
                ya8Var.h3.setAlpha(1.0f);
                ya8Var.h3.setVisibility(8);
                ya8Var.h3.k();
                return;
            default:
                super.onAnimationEnd(animator);
                ya8Var.D2.e();
                ya8Var.x2 = ya8Var.e2;
                q98 q98Var = ya8Var.R1;
                if (q98Var != null && (runnable = q98Var.x) != null) {
                    runnable.run();
                    q98Var.x = null;
                }
                if (ya8Var.A1 && !ya8Var.l2) {
                    ohb ohbVar = ((fhb) ya8Var.G1).d;
                    if (ohbVar.y) {
                        ohbVar.y = false;
                        ohbVar.U();
                    }
                }
                if (!ya8Var.l2 && (s98Var = ya8Var.T2) != null) {
                    s98Var.setVisibility(8);
                }
                ya8Var.L2 = true;
                ya8Var.invalidate();
                return;
        }
    }
}
