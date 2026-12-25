package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l25 extends AnimatorListenerAdapter {
    public final byte a;
    public final o25 b;

    public l25(o25 o25Var, byte b) {
        this.a = b;
        this.b = o25Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o25 o25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                return;
        }
    }
}
