package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k88 extends AnimatorListenerAdapter {
    public final byte a;
    public final t98 b;

    public k88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o88 o88Var;
        Runnable runnable;
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                t98Var.j3 = 0.0f;
                t98Var.h3.setAlpha(1.0f);
                t98Var.h3.setVisibility(8);
                t98Var.h3.k();
                return;
            default:
                super.onAnimationEnd(animator);
                t98Var.D2.e();
                t98Var.x2 = t98Var.e2;
                m88 m88Var = t98Var.R1;
                if (m88Var != null && (runnable = m88Var.x) != null) {
                    runnable.run();
                    m88Var.x = null;
                }
                if (t98Var.A1 && !t98Var.l2) {
                    jgb jgbVar = ((agb) t98Var.G1).d;
                    if (jgbVar.y) {
                        jgbVar.y = false;
                        jgbVar.U();
                    }
                }
                if (!t98Var.l2 && (o88Var = t98Var.T2) != null) {
                    o88Var.setVisibility(8);
                }
                t98Var.L2 = true;
                t98Var.invalidate();
                return;
        }
    }
}
