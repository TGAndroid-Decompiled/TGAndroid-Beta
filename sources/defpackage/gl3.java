package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final na9 b;
    public final xf3 c;
    public final bi3 d;

    public gl3(bi3 bi3Var, na9 na9Var, xf3 xf3Var, byte b) {
        this.a = b;
        this.d = bi3Var;
        this.b = na9Var;
        this.c = xf3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        na9 na9Var = this.b;
        bi3 bi3Var = this.d;
        xf3 xf3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xf3Var.setClipProgress(0.0f);
                xf3Var.setElevation(0.0f);
                bi3Var.d(na9Var);
                bi3Var.x.remove(na9Var);
                bi3Var.A();
                return;
            default:
                animator.removeAllListeners();
                xf3Var.setClipProgress(0.0f);
                xf3Var.setElevation(0.0f);
                bi3Var.d(na9Var);
                bi3Var.x.remove(na9Var);
                bi3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        bi3 bi3Var = this.d;
        switch (b) {
            case 0:
                bi3Var.y();
                return;
            default:
                bi3Var.y();
                return;
        }
    }
}
