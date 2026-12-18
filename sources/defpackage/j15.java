package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j15 extends AnimatorListenerAdapter {
    public final byte a;
    public final m15 b;

    public j15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                m15Var.b.d = 0.0f;
                m15Var.h0 = null;
                m15Var.j(m15Var.P);
                return;
        }
    }
}
