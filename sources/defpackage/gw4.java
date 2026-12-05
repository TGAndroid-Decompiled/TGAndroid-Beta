package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gw4 extends AnimatorListenerAdapter {
    public final byte a;
    public final jw4 b;

    public gw4(jw4 jw4Var, byte b) {
        this.a = b;
        this.b = jw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jw4 jw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                return;
        }
    }
}
