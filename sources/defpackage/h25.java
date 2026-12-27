package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h25 extends AnimatorListenerAdapter {
    public final byte a;
    public final k25 b;

    public h25(k25 k25Var, byte b) {
        this.a = b;
        this.b = k25Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k25 k25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                return;
        }
    }
}
