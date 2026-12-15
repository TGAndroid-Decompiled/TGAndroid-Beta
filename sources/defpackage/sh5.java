package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tg5 b;
    public final uh5 c;

    public sh5(uh5 uh5Var, tg5 tg5Var, byte b) {
        this.a = b;
        this.c = uh5Var;
        this.b = tg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        uh5 uh5Var = this.c;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                uh5Var.O0 = null;
                tg5Var.F = false;
                tg5 tg5Var2 = uh5Var.F;
                if (tg5Var2 != null) {
                    if (tg5Var2.getParent() != null) {
                        uh5Var.removeView(uh5Var.F);
                        uh5Var.F.e();
                    }
                    uh5Var.F = null;
                    return;
                }
                return;
            case 1:
                uh5Var.y.e();
                uh5Var.r = null;
                tg5Var.r = false;
                if (!uh5Var.b) {
                    uh5Var.d();
                    uh5Var.E = null;
                    uh5Var.d = 0L;
                }
                if (uh5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                uh5Var.c = f;
                uh5Var.j();
                uh5Var.g(false);
                if (!uh5Var.b) {
                    uh5Var.l0.setVisibility(8);
                    uh5Var.m0.setVisibility(8);
                    uh5Var.f0.setVisibility(8);
                    uh5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (tg5Var.getParent() != null) {
                    uh5Var.removeView(tg5Var);
                    tg5Var.e();
                    return;
                }
                return;
            default:
                if (tg5Var.getParent() != null) {
                    uh5Var.removeView(tg5Var);
                    tg5Var.e();
                    return;
                }
                return;
        }
    }
}
