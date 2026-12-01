package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k98 extends AnimatorListenerAdapter {
    public final byte a;
    public final ua8 b;

    public k98(ua8 ua8Var, byte b) {
        this.a = b;
        this.b = ua8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o98 o98Var;
        Runnable runnable;
        byte b = this.a;
        ua8 ua8Var = this.b;
        switch (b) {
            case 0:
                ua8Var.j3 = 0.0f;
                ua8Var.h3.setAlpha(1.0f);
                ua8Var.h3.setVisibility(8);
                ua8Var.h3.k();
                return;
            default:
                super.onAnimationEnd(animator);
                ua8Var.D2.e();
                ua8Var.x2 = ua8Var.e2;
                m98 m98Var = ua8Var.R1;
                if (m98Var != null && (runnable = m98Var.x) != null) {
                    runnable.run();
                    m98Var.x = null;
                }
                if (ua8Var.A1 && !ua8Var.l2) {
                    khb khbVar = ((bhb) ua8Var.G1).d;
                    if (khbVar.y) {
                        khbVar.y = false;
                        khbVar.U();
                    }
                }
                if (!ua8Var.l2 && (o98Var = ua8Var.T2) != null) {
                    o98Var.setVisibility(8);
                }
                ua8Var.L2 = true;
                ua8Var.invalidate();
                return;
        }
    }
}
