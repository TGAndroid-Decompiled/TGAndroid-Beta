package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class il3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ub9 b;
    public final ag3 c;
    public final ei3 d;

    public il3(ei3 ei3Var, ub9 ub9Var, ag3 ag3Var, byte b) {
        this.a = b;
        this.d = ei3Var;
        this.b = ub9Var;
        this.c = ag3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ub9 ub9Var = this.b;
        ei3 ei3Var = this.d;
        ag3 ag3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ag3Var.setClipProgress(0.0f);
                ag3Var.setElevation(0.0f);
                ei3Var.d(ub9Var);
                ei3Var.x.remove(ub9Var);
                ei3Var.A();
                return;
            default:
                animator.removeAllListeners();
                ag3Var.setClipProgress(0.0f);
                ag3Var.setElevation(0.0f);
                ei3Var.d(ub9Var);
                ei3Var.x.remove(ub9Var);
                ei3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ei3 ei3Var = this.d;
        switch (b) {
            case 0:
                ei3Var.y();
                return;
            default:
                ei3Var.y();
                return;
        }
    }
}
