package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n98 extends AnimatorListenerAdapter {
    public final byte a;
    public final xa8 b;

    public n98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        r98 r98Var;
        Runnable runnable;
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.j3 = 0.0f;
                xa8Var.h3.setAlpha(1.0f);
                xa8Var.h3.setVisibility(8);
                xa8Var.h3.k();
                return;
            default:
                super.onAnimationEnd(animator);
                xa8Var.D2.e();
                xa8Var.x2 = xa8Var.e2;
                p98 p98Var = xa8Var.R1;
                if (p98Var != null && (runnable = p98Var.x) != null) {
                    runnable.run();
                    p98Var.x = null;
                }
                if (xa8Var.A1 && !xa8Var.l2) {
                    nhb nhbVar = ((ehb) xa8Var.G1).d;
                    if (nhbVar.y) {
                        nhbVar.y = false;
                        nhbVar.U();
                    }
                }
                if (!xa8Var.l2 && (r98Var = xa8Var.T2) != null) {
                    r98Var.setVisibility(8);
                }
                xa8Var.L2 = true;
                xa8Var.invalidate();
                return;
        }
    }
}
